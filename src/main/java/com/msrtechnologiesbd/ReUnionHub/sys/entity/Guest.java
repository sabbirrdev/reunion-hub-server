package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.GuestType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "GUESTS")
public class Guest extends BaseEntity {

    @ManyToOne
    private ReunionRegistration registration;
    private String name;
    @Enumerated(EnumType.STRING)
    private GuestType guestType; // SPOUSE, CHILD, PARENT
    private BigDecimal fee;
    private Integer age;
}
