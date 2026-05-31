package com.msrtechnologiesbd.ReUnionHub.base;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */
@Data
@MappedSuperclass
public class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "active", columnDefinition = "boolean default true")
    private Boolean active = true;

    // Creation audit
    @Column(name = "entry_user", updatable = false, nullable = false)
    private Long entryUser;

    @Column(name = "entry_date", updatable = false, nullable = false)
    private LocalDateTime entryDate;

    // Update audit
    @Column(name = "update_user", insertable = false)
    private Long updateUser;

    @Column(name = "update_date", insertable = false)
    private LocalDateTime updateDate;

    @Column(name = "entry_app_user_code", length = 50)
    private String entryAppUserCode;

    @Column(name = "update_app_user_code", length = 50)
    private String updateAppUserCode;

    // ✅ Approval-related fields
    @Column(name = "is_approved", columnDefinition = "boolean default false")
    private Boolean isApproved = false;

    @Column(name = "approved_by")
    private Long approvedBy;

    @Column(name = "approved_date")
    private LocalDateTime approvedDate;
}

