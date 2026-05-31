package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizResultModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizStartModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizSubmitRequestModel;

public interface QuizService extends BaseService<QuizDto> {

    QuizStartModel startQuiz(Long quizId,Long userId);

}
