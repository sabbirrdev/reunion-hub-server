package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.RafflePrize;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class RaffleWinnerDto extends BaseDto {

    private Long registrationId;
    private String fullName;
    private String email;
    private String phone;

    private String prizeTitle;
    private Integer prizeRank;

    private String method;

}
