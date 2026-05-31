package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "qr_scan_logs")
public class QRScanLog extends BaseEntity {

    @ManyToOne
    private Ticket ticket;

    @ManyToOne
    @JoinColumn(name = "scannedBy")
    private AppUser scannedBy;

    private String status; // VALID, INVALID, ALREADY_USED
}
