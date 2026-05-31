package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PaymentDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.PaymentRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.PaymentResponseModel;
import org.springframework.data.domain.Page;

import java.util.Map;

public interface PaymentService {

    Page<PaymentDto> getMyPayments(BasePageableRequest pageableRequest, Long userId);
    String initiatePayment(PaymentDto paymentDto, Long userId);
    void handleSuccess(Map<String, String> params);
}
