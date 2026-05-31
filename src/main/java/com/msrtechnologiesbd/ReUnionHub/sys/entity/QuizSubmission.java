package com.msrtechnologiesbd.ReUnionHub.sys.entity;

import com.msrtechnologiesbd.ReUnionHub.base.BaseEntity;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.user_management.AppUser;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "quiz_submissions",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"quiz_id", "reunion_registration_id"}
                )
        }
)
public class QuizSubmission extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reunion_registration_id", nullable = false)
    private ReunionRegistration reunionRegistration;

    private Integer score = 0;

    private Integer totalCorrect = 0;

    private Integer totalQuestions = 0;

    private LocalDateTime submittedAt;
}
