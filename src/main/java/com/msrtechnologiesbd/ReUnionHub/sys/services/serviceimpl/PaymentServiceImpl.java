package com.msrtechnologiesbd.ReUnionHub.sys.services.serviceimpl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.config.SSLCommerzConfig;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PaymentDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.SSLPaymentRequestDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Payment;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.PaymentRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.repository.ReunionRegistrationRepo;
import com.msrtechnologiesbd.ReUnionHub.sys.services.PaymentService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentMethod;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentStatus;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.RegistrationStatus;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final SSLCommerzConfig config;
    private final PaymentRepo paymentRepo;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ReunionRegistrationRepo reunionRegistrationRepo;
    private final BaseUtils baseUtils;
    private final ModelMapper modelMapper;

    @Transactional
    @Override
    public String initiatePayment(PaymentDto paymentDto, Long userId) {

        ReunionRegistration registration = reunionRegistrationRepo.findById(paymentDto.getRegistrationId()).orElseThrow(() -> new RuntimeException("Registration not found"));

        String txnId = generateTransactionId(PaymentMethod.SSLCOMMERZ); // Unique transaction ID

        // ✅ Pre-save the Payment
        Payment payment = new Payment();
        payment.setReunionRegistration(registration);
        payment.setTransactionId(txnId);
        payment.setStatus(PaymentStatus.PENDING);
        payment.setAmount(registration.getTotalAmount());
        payment.setPaymentMethod(PaymentMethod.SSLCOMMERZ);
        payment.setEntryDate(LocalDateTime.now());
        payment.setEntryUser(userId);
        paymentRepo.save(payment);



        Logger logger =  Logger.getGlobal();
        logger.info("PAYMENT DTO "+ paymentDto.getRegistrationId());
        logger.info("CUSTOMER NAME "+ registration.getFullName());
        SSLPaymentRequestDto request = getSslPaymentRequestDto(registration, txnId);
        logger.info("SSLCommerz REQUEST: " + request.toString());
//        request.setCus_add1(registration.getaz);
//        request.setCus_city(order.getDeliveryAddress().getDistrict());
//        request.setCus_postcode(order.getDeliveryAddress().getPostCode().toString());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        ObjectMapper mapper = new ObjectMapper();
        Map<String, String> map = mapper.convertValue(request, new TypeReference<>() {});
        body.setAll(map);
        body.add("store_id", config.getStoreId());
        body.add("store_passwd", config.getStorePassword());
        logger.info("SSLCommerz REQUEST BODY: " + body);
        HttpEntity<MultiValueMap<String, String>> httpEntity = new HttpEntity<>(body, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(config.getInitUrl(), httpEntity, Map.class);

        logger.info("SSLCommerz Response: " + response.getBody());

        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return (String) response.getBody().get("GatewayPageURL");
        } else {
            throw new RuntimeException("Failed to create SSLCommerz Payment");
        }
    }

    private @NonNull SSLPaymentRequestDto getSslPaymentRequestDto(ReunionRegistration registration, String txnId) {
        SSLPaymentRequestDto request = new SSLPaymentRequestDto();
        request.setTotal_amount(String.valueOf(registration.getTotalAmount()));
        request.setTran_id(txnId); // Unique ID
        request.setSuccess_url(config.getSuccessUrl());
        request.setFail_url(config.getFailUrl());
        request.setCancel_url(config.getCancelUrl());
        request.setIpn_url(config.getSuccessUrl());
        request.setCus_name(registration.getFullName());
        request.setCus_phone(registration.getPhone()); // Optional
        request.setCus_email(registration.getEmail()); // Optional
        return request;
    }

    @jakarta.transaction.Transactional
    @Override
    public void handleSuccess(Map<String, String> params) {
        Logger.getGlobal().info("params: " + params );
        String txnId = params.get("tran_id");
        String status = params.get("status");

        Logger.getGlobal().info("Payment Success: " + txnId + " " + status);

        // Find payment by transactionId
        Payment payment = paymentRepo.findByTransactionId(txnId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(PaymentStatus.SUCCESS);
        paymentRepo.save(payment);

        // Also update Order if needed
        ReunionRegistration reunionRegistration = payment.getReunionRegistration();
        reunionRegistration.setRegistrationStatus(RegistrationStatus.COMPLETE);
        reunionRegistrationRepo.save(reunionRegistration);
    }

    @Override
    public Page<PaymentDto> getMyPayments(BasePageableRequest pageableRequest, Long userId) {
        Pageable pageable = baseUtils.getPageRequest(pageableRequest.getPage(), pageableRequest.getSize());

        Page<Payment> page = paymentRepo.findByReunionRegistration_AppUser_Id(userId, pageable);

        List<PaymentDto> dtoList = convertEntityListToDtoList(page.getContent().stream());
        return new PageImpl<>(dtoList, pageable, page.getTotalElements());
    }

    private Payment generateEntity(PaymentDto dto, boolean isSaved) {
        Payment entity = new Payment();
        BeanUtils.copyProperties(dto, entity);
        if (isSaved) {
            baseUtils.setEntryUserInfo(entity);
        } else {
            Payment dbEntity = paymentRepo.findById(dto.getId())
                            .orElseThrow(() ->
                                    new RuntimeException("Payment not found"));
            baseUtils.setUpdateUserInfo(entity, dbEntity);
        }

        return entity;
    }

    private PaymentDto generateDto(Payment entity) {
        return modelMapper.map(entity, PaymentDto.class);
    }

    private List<PaymentDto> convertEntityListToDtoList(Stream<Payment> entityStream) {
        return entityStream.map(this::generateDto).collect(Collectors.toList());
    }
    private String generateTransactionId(PaymentMethod paymentMethod) {

        String prefix = "RUH";
        String method = paymentMethod.name();
        String datetime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        int random = ThreadLocalRandom.current().nextInt(1000, 9999);
        return prefix
                + "-"
                + method
                + "-"
                + datetime
                + "-"
                + random;
    }
}
