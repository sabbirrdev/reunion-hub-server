package com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management;
import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "password_policy")
public class PasswordPolicy extends BaseEntity {

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "min_length", nullable = false)
    private Integer minLength;

    @Column(name = "sequential", columnDefinition = "boolean default false")
    private Boolean sequential = false;

    @Column(name = "special_char", columnDefinition = "boolean default false")
    private Boolean specialChar = false;

    @Column(name = "alphanumeric", columnDefinition = "boolean default false")
    private Boolean alphanumeric = false;

    @Column(name = "upper_lower", columnDefinition = "boolean default false")
    private Boolean upperLower = false;

    @Column(name = "match_username", columnDefinition = "boolean default false")
    private Boolean matchUsername = false;

    @Column(name = "password_remember")
    private Integer passwordRemember;

    @Column(name = "password_age")
    private Integer passwordAge;

    @Column(name = "dev_code")
    private Integer devCode;
}
