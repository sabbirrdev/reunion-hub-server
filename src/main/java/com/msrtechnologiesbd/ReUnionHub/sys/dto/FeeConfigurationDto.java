package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.FeeType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
public class FeeConfigurationDto extends BaseDto {
    private String feeName;
    private BigDecimal baseAmount;   // actual event fee
    private Boolean active = true;
    private FeeType feeType;
}
