package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class QuizSubmissionDto extends BaseDto {
    private Integer quizId;
    private Integer reunionRegistrationId;
    private Integer score = 0;
    private Integer totalCorrect = 0;
    private Integer totalQuestions = 0;
    private LocalDateTime submittedAt;

}
