package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.RegistrationStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class ReunionRegistrationDto extends BaseDto {

    private AppUser appUser;
    private ParticipantType participantType;
    private RegistrationStatus registrationStatus;

    private String fullName;
    private String email;
    private String phone;
    private String bloodGroup;
    private String imgUrl;

    private Integer batchYear;
    private String departmentName;

    private String profession;
    private String company;

    private String tshirtSize;
    private String foodPreference;

    private Integer guestCount = 0;

    private Boolean checkedIn = false;
    private LocalDateTime checkedInAt;
    private String specialNotes;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal registrationFee;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal platformCharge;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal discount;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;
    private Boolean paymentCompleted = false;
}
