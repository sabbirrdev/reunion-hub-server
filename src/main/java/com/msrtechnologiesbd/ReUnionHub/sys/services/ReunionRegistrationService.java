package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.ReunionRegistrationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.ReunionRegistration;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import com.msrtechnologiesbd.ReUnionHub.sys.model.RegisterRequestModel;
import org.springframework.data.domain.Page;

import java.util.Optional;


public interface ReunionRegistrationService {
    ReunionRegistrationDto save(RegisterRequestModel obj);
    Page<ReunionRegistrationDto> getPageableAllData(BasePageableRequest pageableBodyRequest, Long userId);
    Page<ReunionRegistrationDto> getPageableMyRegistration(BasePageableRequest pageableBodyRequest, Long userId);
}
