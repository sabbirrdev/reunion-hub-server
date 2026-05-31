package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
public class RefreshTokenDto extends BaseDto implements Serializable {

    private String refreshToken;
    private Instant expireTime;
    private Long appUserId;

}
