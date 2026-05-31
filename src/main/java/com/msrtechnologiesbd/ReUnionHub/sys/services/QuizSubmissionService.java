package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.base.BaseService;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizSubmissionDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizResultModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizSubmitRequestModel;

public interface QuizSubmissionService extends BaseService<QuizSubmissionDto> {

    QuizResultModel submitQuiz(QuizSubmitRequestModel request,Long userId);
}
