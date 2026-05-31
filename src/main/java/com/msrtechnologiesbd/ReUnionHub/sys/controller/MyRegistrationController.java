package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BasePageableRequest;
import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.services.ReunionRegistrationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.PROCESS_COMPLETE_BN;

@AllArgsConstructor
@RestController
@RequestMapping(SYSTEM_ADMIN_END_POINT+"my-registration")
public class MyRegistrationController {

    private final BaseUtils baseUtils;
    private final ReunionRegistrationService reunionRegistrationService;
    private final AuthTokenUtils authTokenUtils;

    @PutMapping(value = PAGEABLE_DATA_PATH)
    public BaseResponse getAllPageableData(@Valid @RequestBody BasePageableRequest basePageableRequest, HttpServletRequest request) {
        try {
            return baseUtils.generateSuccessResponse(reunionRegistrationService.getPageableMyRegistration(basePageableRequest,authTokenUtils.getUserIdFromRequest(request)), PROCESS_COMPLETE, PROCESS_COMPLETE_BN);
        } catch (Exception e) {
            return baseUtils.generateErrorResponse(e);
        }
    }
}
