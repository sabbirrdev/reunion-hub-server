package com.msrtechnologiesbd.ReUnionHub.sys.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;


@Data
@AllArgsConstructor
public class CalculationResult {

    private BigDecimal baseFee;
    private BigDecimal guestFee;
    private BigDecimal platformFee;
    private BigDecimal totalAmount;
}
