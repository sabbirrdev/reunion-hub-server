package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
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
@Entity
@Table(
        name = "REUNION_REGISTRATION",
        indexes = {
                @Index(name = "idx_reg_user", columnList = "user_id"),
                @Index(name = "idx_reg_status", columnList = "Status"),
                @Index(name = "idx_reg_phone", columnList = "phone")
        }
)
public class ReunionRegistration extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser appUser;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private ParticipantType participantType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private RegistrationStatus registrationStatus;


    @Column(name = "fullName",nullable = false)
    private String fullName;
    @Column(name = "email",unique = true,nullable = false)
    private String email;
    @Column(name = "phone",nullable = false)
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
    @Column(columnDefinition = "TEXT")
    private String specialNotes;


    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal registrationFee = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal platformCharge = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal discount = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount = BigDecimal.ZERO;


    private Boolean paymentCompleted = false;

}
