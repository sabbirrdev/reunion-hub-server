package com.msrtechnologiesbd.ReUnionHub.sys.model;

import lombok.Data;

@Data
public class QuizResultModel {

    private Long submissionId;

    private int totalQuestions;
    private int correctAnswers;
    private int score;
}
