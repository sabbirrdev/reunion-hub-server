package com.msrtechnologiesbd.ReUnionHub.sys.services;
import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.AppUserDto;

public interface ApplicationUserService extends BaseService<AppUserDto> {
    AppUserDto getUserByUserId(Long userId);
}
