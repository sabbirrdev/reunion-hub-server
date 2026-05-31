package com.msrtechnologiesbd.ReUnionHub.sys.controller;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PaymentDto;
import com.msrtechnologiesbd.ReUnionHub.sys.services.PaymentService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.logging.Logger;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.PROCESS_COMPLETE_BN;

@RestController
@RequestMapping(PRIVET_ENDPOINT+"payment")
@AllArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final BaseUtils baseUtils;
    private final AuthTokenUtils authTokenUtils;

    @PostMapping(value = "/pay")
    public BaseResponse initiatePayment(@Valid @RequestBody PaymentDto paymentDto, HttpServletRequest request) {
        try {
            String gatewayUrl = paymentService.initiatePayment(paymentDto, authTokenUtils.getUserIdFromRequest(request));
            return baseUtils.generateSuccessResponse(gatewayUrl, "Payment gateway initialized", "পেমেন্ট গেটওয়ে তৈরি হয়েছে");
        } catch (Exception ex) {
            return baseUtils.generateErrorResponse(ex);
        }
    }

    @PostMapping("/success")
    public BaseResponse paymentSuccess(@RequestParam Map<String, String> params) {
        try {
            String txnId = params.get("tran_id");
            paymentService.handleSuccess(params); // Implement update logic inside service
            return baseUtils.generateSuccessResponse(txnId, "Payment successful", "পেমেন্ট সফল হয়েছে");
        } catch (Exception ex) {
            Logger.getGlobal().info("Payment Exception: " + ex );
            return baseUtils.generateErrorResponse(ex);
        }
    }

    @PostMapping("/fail")
    public BaseResponse paymentFail(@RequestParam Map<String, String> params) {
        return baseUtils.generateErrorResponse(new Exception("Payment failed"));
    }

    @PostMapping("/cancel")
    public BaseResponse paymentCancel(@RequestParam Map<String, String> params) {
        return baseUtils.generateErrorResponse(new Exception("Payment cancelled"));
    }

    @PutMapping(value = PAGEABLE_DATA_PATH)
    public BaseResponse getAllPageableData(@Valid @RequestBody BasePageableRequest basePageableRequest, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(paymentService.getMyPayments(basePageableRequest, authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}


