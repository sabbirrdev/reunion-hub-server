package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseController;
import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.QuizDto;
import com.msrtechnologiesbd.ReUnionHub.sys.services.QuizService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;

@RestController
@AllArgsConstructor
@RequestMapping(SYSTEM_ADMIN_END_POINT+"quiz")
public class QuizController implements BaseController<QuizDto> {
    private final BaseUtils baseUtils;
    private final QuizService quizService;
    private final AuthTokenUtils authTokenUtils;



    @GetMapping("/start/{quizId}")
    public BaseResponse startQuiz( @PathVariable Long quizId, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse( quizService.startQuiz(quizId,authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }


    @PostMapping
    @Override
    public BaseResponse save(@Valid @RequestBody QuizDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse( quizService.save(body,authTokenUtils.getUserIdFromRequest(request)) , SAVE_MESSAGE, SAVE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
    @Override
    @PutMapping
    public BaseResponse update(@Valid @RequestBody QuizDto body, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(quizService.update(body, authTokenUtils.getUserIdFromRequest(request)), UPDATE_MESSAGE, UPDATE_MESSAGE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }

    @Override
    @DeleteMapping
    public BaseResponse delete(@Valid @RequestBody QuizDto body, HttpServletRequest request) {
        try {
            if (quizService.delete(body, authTokenUtils.getUserIdFromRequest(request))) {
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
            return baseUtils.generateSuccessResponse(quizService.getPageableAllData(basePageableRequest,authTokenUtils.getUserIdFromRequest(request)));
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
