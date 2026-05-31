package com.msrtechnologiesbd.ReUnionHub.sys.model;

import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentResponseModel {

    private String gatewayUrl;
    private String transactionId;
    private BigDecimal baseAmount;
    private BigDecimal platformCharge;
    private BigDecimal totalAmount;
}
