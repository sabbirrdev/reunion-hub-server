package com.msrtechnologiesbd.ReUnionHub.sys.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PlatformChargeModel {

    private BigDecimal baseAmount;

    private BigDecimal platformCharge;

    private BigDecimal totalAmount;
}
