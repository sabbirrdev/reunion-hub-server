package com.msrtechnologiesbd.ReUnionHub.sys.model;

import com.msrtechnologiesbd.ReUnionHub.sys.dto.AnswerDto;
import lombok.Data;

import java.util.List;

@Data
public class QuizSubmitRequestModel {

    private Long quizId;
    private List<AnswerDto> answers;
}
