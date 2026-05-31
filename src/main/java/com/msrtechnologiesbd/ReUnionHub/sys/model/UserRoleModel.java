package com.msrtechnologiesbd.ReUnionHub.sys.model;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.UserRoleDetailsDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.UserRoleMasterDto;
import lombok.Data;

import java.util.List;

@Data
public class UserRoleModel {
    private UserRoleMasterDto userRoleMaster;
    private List<UserRoleDetailsDto> userRoleDetailsList;

}