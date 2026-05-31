package com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@EqualsAndHashCode(callSuper = true)
@Data
@Table(name = "refresh_token")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RefreshToken extends BaseEntity {
    @Column(name = "token")
    private String refreshToken;
    @Column(name = "expire_time")
    private Instant expireTime;

    @Column(name = "app_user_id")
    private Long appUserId;

}
