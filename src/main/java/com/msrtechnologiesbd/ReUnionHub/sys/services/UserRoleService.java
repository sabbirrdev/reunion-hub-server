package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.UserRoleMasterDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.UserRoleModel;

import java.util.List;

public interface UserRoleService extends BaseService<UserRoleModel> {
    List<UserRoleMasterDto> getRoleListByUser(Long appUserId, Long userId);
}
