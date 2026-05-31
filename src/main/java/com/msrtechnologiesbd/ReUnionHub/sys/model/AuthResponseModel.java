package com.msrtechnologiesbd.ReUnionHub.sys.model;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import lombok.*;

/**
 * @version 1.0.0
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since March 1, 2024
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthResponseModel {
    private String accessToken;
    private String refreshToken;
    private Integer userTypeId;
    private ParticipantType appUserType;
    private long loginTime;
    private long loginExpierDuration;
}
