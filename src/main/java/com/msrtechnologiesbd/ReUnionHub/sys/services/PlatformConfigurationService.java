package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PlatformConfigurationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.PlatformChargeModel;

import java.math.BigDecimal;

public interface PlatformConfigurationService extends BaseService<PlatformConfigurationDto> {

    BigDecimal calculatePlatformCharge(BigDecimal baseAmount);}
