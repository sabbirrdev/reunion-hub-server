package com.msrtechnologiesbd.ReUnionHub.sys.controller;

import com.msrtechnologiesbd.ReUnionHub.base.BaseResponse;
import com.msrtechnologiesbd.ReUnionHub.base.BaseUtils;
import com.msrtechnologiesbd.ReUnionHub.sys.dto.RefreshTokenDto;
import com.msrtechnologiesbd.ReUnionHub.sys.model.AuthResponseModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.LoginRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.RegisterRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.services.AuthService;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.AuthTokenUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.*;
import static com.msrtechnologiesbd.ReUnionHub.base.BaseConstants.PROCESS_COMPLETE_BN;

@RestController
@RequestMapping(AUTHENTICATION_ENDPOINT)
public class AuthController {
    @Autowired
    private BaseUtils baseUtils;
    @Autowired
    private AuthService authService;
    @Autowired
    private AuthTokenUtils authTokenUtils;
    @Autowired
    private UserDetailsService userDetailsService;

    @PostMapping("signin")
    public BaseResponse signIn(@Valid @RequestBody LoginRequestModel requestModel) {
        try {
            AuthResponseModel authResponseModel = authService.signIn(requestModel);
            return baseUtils.generateSuccessResponse(authResponseModel,PROCESS_COMPLETE,PROCESS_COMPLETE_BN);
        } catch (InternalAuthenticationServiceException e) {
           return BaseResponse.builder()
                    .status(false)
                    .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message(e.getMessage())
                    .build();
        } catch (Exception e) {
            return BaseResponse.builder()
                    .status(false)
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .message("Wrong username or password")
                    .build();
        }
    }

    @PostMapping("/refresh-token")
    public BaseResponse refreshToken(@Valid @RequestBody Map<String, String> body) {
        String refreshToken = body.get("refreshToken");

        if (refreshToken == null || !authTokenUtils.verifyRefreshToken(refreshToken)) {
            return baseUtils.generateErrorResponse(new RuntimeException("Invalid Token"));
        }

        RefreshTokenDto refreshTokenDto = authTokenUtils.getRefreshToken(refreshToken);
        UserDetails userDetails = userDetailsService.loadUserByUsername(
                authTokenUtils.getUsernameById(refreshTokenDto.getAppUserId()));

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        String newAccessToken = authTokenUtils.generateJWTToken(authentication);

        return baseUtils.generateSuccessResponse(Map.of(
                "accessToken", newAccessToken,
                "refreshToken", refreshToken
        ),PROCESS_COMPLETE,PROCESS_COMPLETE_BN);
    }

//    @PostMapping("signup")
//    public BaseResponse registerUser(@Valid @RequestBody RegisterRequestModel requestModel) {
//        if (requestModel.getEmail().isEmpty() || requestModel.getPassword().isEmpty()) {
//            return baseUtils.generateErrorResponse(new Exception("Username and/or password are empty"));
//        }
//        try{
//            AuthResponseModel authResponseModel =  authService.signUp(requestModel);
//            return  baseUtils.generateSuccessResponse(authResponseModel,PROCESS_COMPLETE,PROCESS_COMPLETE_BN);
//
//        }catch (Exception ex){
//            return  baseUtils.generateErrorResponse(ex);
//        }
//    }
}