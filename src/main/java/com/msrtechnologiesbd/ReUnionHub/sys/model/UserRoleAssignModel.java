package com.msrtechnologiesbd.ReUnionHub.sys.model;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.UserRoleAssignDetailsDto;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.UserRoleAssignMasterDto;
import lombok.Data;

import java.util.List;

@Data
public class UserRoleAssignModel {
    private UserRoleAssignMasterDto master;
    private List<UserRoleAssignDetailsDto> detailsList;
}
