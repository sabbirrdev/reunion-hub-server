package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tickets",
        indexes = {
                @Index(name = "idx_ticket_code", columnList = "ticketCode")
        })
public class Ticket  extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "registration_id", unique = true)
    private ReunionRegistration registration;

    @Column(unique = true, nullable = false)
    private String ticketCode;

    private String qrCodeUrl;

    private Boolean isUsed = false;

}