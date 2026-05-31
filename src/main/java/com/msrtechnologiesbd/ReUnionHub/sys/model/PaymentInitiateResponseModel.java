package com.msrtechnologiesbd.ReUnionHub.sys.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentInitiateResponseModel {

    private String gatewayUrl;
    private String transactionId;
    private BigDecimal baseAmount;
    private BigDecimal platformCharge;
    private BigDecimal totalPayable;
}
