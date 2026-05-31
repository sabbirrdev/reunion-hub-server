package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "announcements")
public class Announcement extends BaseEntity {

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String imageUrl;

    @ManyToOne
    private AppUser createdBy;
}
