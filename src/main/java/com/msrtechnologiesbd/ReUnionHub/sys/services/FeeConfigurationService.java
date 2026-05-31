package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.FeeConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.FeeType;

import java.math.BigDecimal;
import java.util.List;

public interface FeeConfigurationService extends BaseService<FeeConfigurationDto> {

    FeeConfigurationDto getByType(FeeType type);
    List<FeeConfigurationDto> getAllActive();
    BigDecimal calculateFee(FeeType type, int quantity);
}
