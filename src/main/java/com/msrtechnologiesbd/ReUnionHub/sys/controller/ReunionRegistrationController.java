package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.ReunionRegistrationDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.RegisterRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.services.ReunionRegistrationService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;

@AllArgsConstructor
@RestController
@RequestMapping(PUBLIC_ENDPOINT)
public class ReunionRegistrationController {

    private final BaseUtils baseUtils;
    private final ReunionRegistrationService reunionRegistrationService;
    private final AuthTokenUtils authTokenUtils;

    @PostMapping("registration")
    public BaseResponse reunionRegistration(@Valid @RequestBody RegisterRequestModel requestModel) {
        if (requestModel.getEmail().isEmpty() || requestModel.getPassword().isEmpty()) {
            return baseUtils.generateErrorResponse(new Exception("Username and/or password are empty"));
        }
        try{
            ReunionRegistrationDto reunionRegistrationDto =  reunionRegistrationService.save(requestModel);
            return  baseUtils.generateSuccessResponse(reunionRegistrationDto,PROCESS_COMPLETE,PROCESS_COMPLETE_BN);

        }catch (Exception ex){
            return  baseUtils.generateErrorResponse(ex);
        }
    }
}
