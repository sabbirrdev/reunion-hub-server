package com.msrtechnologiesbd.ReUnionHub.sys.dto;
import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @version 1.0.0
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since March 1, 2024
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class AppUserDto extends BaseDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long passwordPolicyId;
    private String passwordPolicyName;
    private String username;
    private String password;
    private Long userTypeId;
    private ParticipantType appUserType;
    private String otp;

}
