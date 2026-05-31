package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseController;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizSubmissionDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.QuizSubmitRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.services.QuizSubmissionService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;

@RestController
@RequestMapping(SYSTEM_ADMIN_END_POINT+"quiz-submission")
@AllArgsConstructor
public class QuizSubmissionController implements BaseController<QuizSubmissionDto> {
    private final BaseUtils baseUtils;
    private final AuthTokenUtils authTokenUtils;
    private final QuizSubmissionService quizSubmissionService;


    @PostMapping
    public BaseResponse quizSubmission(@Valid @RequestBody QuizSubmitRequestModel body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse( quizSubmissionService.submitQuiz(body,authTokenUtils.getUserIdFromRequest(request)) , SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    public BaseResponse save(@Valid @RequestBody QuizSubmissionDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse( quizSubmissionService.save(body,authTokenUtils.getUserIdFromRequest(request)) , SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
    @Override
    @PutMapping
    public BaseResponse update(@Valid @RequestBody QuizSubmissionDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(quizSubmissionService.update(body, authTokenUtils.getUserIdFromRequest(request)), UPDATE_MESSAGE, UPDATE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @DeleteMapping
    public BaseResponse delete(@Valid @RequestBody QuizSubmissionDto body, HttpServletRequest request) {
        try {
            if (quizSubmissionService.delete(body, authTokenUtils.getUserIdFromRequest(request))) {
                return baseUtils.generateSuccessResponse(null, DELETE_MESSAGE, DELETE_MESSAGE_BN);
            } else {
                return baseUtils.generateSuccessResponse(null, DELETE_MESSAGE_FAILED, DELETE_MESSAGE_FAILED_BN);
            }
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    public BaseResponse getDropdownList(HttpServletRequest request) {
        return null;
    }


    @Override
    @GetMapping(value = GET_OBJECT_BY_ID, produces = EXTERNAL_MEDIA_TYPE)
    public BaseResponse getById(@PathVariable(OBJECT_ID) Long id, HttpServletRequest request) {
        return null;
    }

    @Override
    @PutMapping(value = PAGEABLE_DATA_PATH)
    public BaseResponse getAllPageableData(@Valid @RequestBody BasePageableRequest basePageableRequest, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(quizSubmissionService.getPageableAllData(basePageableRequest,authTokenUtils.getUserIdFromRequest(request)));
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
