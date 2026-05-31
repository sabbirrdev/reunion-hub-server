package com.msrtechnologiesbd.ReUnionHub.sys.dto;

import com.msrtechnologiesbd.ReUnionHub.base.BaseDto;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.Quiz;
import com.msrtechnologiesbd.ReUnionHub.sys.entity.QuizOption;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class QuizQuestionDto extends BaseDto {

    private Long quizId;
    private String questionText;
    private List<QuizOptionDto> options = new ArrayList<>();

}
