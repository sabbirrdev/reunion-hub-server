package com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @version 1.0.0
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since March 1, 2024
 */

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "app_user")
public class AppUser extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Column(name = "username", length = 50, nullable = false, unique = true)
    private String username;

    @Column(name = "display_name", length = 100)
    private String displayName;

    @JsonIgnore
    @Column(name = "password", nullable = false)
    private String password;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "password_policy_id", nullable = false)
    private PasswordPolicy passwordPolicy;

    @Column(name = "user_type_id",nullable = false)
    private Integer userTypeId;

    @Enumerated(EnumType.STRING)
    @Column(name = "app_user_type",nullable = false)
    private ParticipantType appUserType;

    @Column(name = "is_account_expired", columnDefinition = "boolean default false")
    private Boolean accountExpired = false;

    @Column(name = "is_credentials_expired", columnDefinition = "boolean default false")
    private Boolean credentialsExpired = false;

    @Column(name = "is_account_locked", columnDefinition = "boolean default false")
    private Boolean accountLocked = false;

    @Column(name = "otp")
    private String otp;

}
