package com.msrtechnologiesbd.ReUnionHub.sys.model;

import lombok.Data;

import java.util.List;

@Data
public class QuizQuestionViewModel {
    private Long id;
    private String questionText;
    private List<QuizOptionViewModel> options;
}
