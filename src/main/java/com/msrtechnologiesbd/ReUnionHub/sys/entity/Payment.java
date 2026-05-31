package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentMethod;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.PaymentStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "PAYMENT")
@EqualsAndHashCode(callSuper = true)
public class Payment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reunion_registration_id", nullable = false)
    private ReunionRegistration reunionRegistration;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus status;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "transaction_id", unique = true, nullable = false, length = 100)
    private String transactionId;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    @Column(name = "gateway_response")
    private String gatewayResponse;

    @Column(name = "remarks")
    private String remarks;

}

