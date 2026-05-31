package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class QuizOptionDto extends BaseDto {
    private Long quizQuestionId;
    private String optionText;
    private Boolean isCorrect = false;
}
