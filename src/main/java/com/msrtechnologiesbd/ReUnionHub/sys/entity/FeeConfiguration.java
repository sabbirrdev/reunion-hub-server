package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.FeeType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "fee_configuration")
public class FeeConfiguration extends BaseEntity {

    @Column(unique = true)
    private String feeName;

    @Enumerated(EnumType.STRING)
    private FeeType feeType;

    private BigDecimal baseAmount;

    private Boolean active = true;
}
