package com.msrtechnologiesbd.ReUnionHub.sys.model;

import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentMethod;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequestModel {

    private Integer guestCount;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
}
