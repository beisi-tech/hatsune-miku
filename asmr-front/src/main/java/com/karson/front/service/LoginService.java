package com.karson.front.service;

import com.karson.common.request.LoginMobileRequest;
import com.karson.common.request.LoginRequest;
import com.karson.common.response.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface LoginService {
    LoginResponse login(LoginRequest loginRequest);

    LoginResponse phoneLogin(LoginMobileRequest loginRequest, HttpServletRequest request);
}
