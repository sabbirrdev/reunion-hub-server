package com.msrtechnologiesbd.ReUnionHub.sys.services;

import com.msrtechnologiesbd.ReUnionHub.sys.model.AuthResponseModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.LoginRequestModel;
import com.msrtechnologiesbd.ReUnionHub.sys.model.RegisterRequestModel;

public interface AuthService {
    AuthResponseModel signIn(LoginRequestModel  loginRequestModel);
    AuthResponseModel signUp(RegisterRequestModel registerRequestModel);
}
