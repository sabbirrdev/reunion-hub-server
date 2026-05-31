package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "Departments")
public class Department extends BaseEntity {
    @Column(unique = true)
    private String name;
}
