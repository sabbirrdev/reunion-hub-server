package com.msrtechnologiesbd.ReUnionHub.sys.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class QuizStartModel {

    private Long quizId;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<QuizQuestionViewModel> questions;
}
