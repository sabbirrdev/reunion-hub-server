package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PlatformChargeType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
public class PlatformConfigurationDto extends BaseDto {
    private String name; // SSL_COMMERZ
    private BigDecimal percentageCharge; // e.g. 2.5%
    private BigDecimal fixedCharge; // optional
    private Boolean active = true;
    private PlatformChargeType chargeType;
}
