package com.karson.admin.service;

import com.karson.common.request.LoginAdminRequest;
import com.karson.common.response.LoginAdminResponse;
import com.karson.common.response.SystemAdminResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface LoginService {

    LoginAdminResponse login(LoginAdminRequest loginAdminRequest, HttpServletRequest request);

    void register(LoginAdminRequest loginAdminRequest);

    SystemAdminResponse getAdminInfo();
}
