package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PlatformChargeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "platform_configuration")
public class PlatformConfiguration extends BaseEntity {

    private String name; // SSL_COMMERZ
    private BigDecimal percentageCharge; // e.g. 2.5%
    private BigDecimal fixedCharge; // optional
    @Enumerated(EnumType.STRING)
    private PlatformChargeType chargeType; // PERCENTAGE / FIXED
    private Boolean active = true;
}
