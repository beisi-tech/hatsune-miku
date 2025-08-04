package com.karson.front.controller;

import com.karson.common.request.LoginRequest;
import com.karson.common.response.CommonResult;
import com.karson.common.response.LoginResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "测试")
public class testController {


    @Operation(summary = "测试接口")
    @GetMapping("/test")
    public CommonResult<String> test() {
        return CommonResult.success("成功");
    }
}
