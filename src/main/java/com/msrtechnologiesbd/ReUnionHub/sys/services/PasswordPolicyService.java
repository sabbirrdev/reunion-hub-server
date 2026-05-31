package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.PasswordPolicyDto;

public interface PasswordPolicyService extends BaseService<PasswordPolicyDto> {

    PasswordPolicyDto getPublicPasswordPolicyById(Long id);

}
