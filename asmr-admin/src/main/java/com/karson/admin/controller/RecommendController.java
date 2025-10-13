package com.karson.admin.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.karson.common.config.redis.RedisConfig;
import com.karson.common.request.AlbumRequest;
import com.karson.common.request.AlbumSearchRequest;
import com.karson.common.request.PageParamRequest;
import com.karson.common.response.AlbumResponse;
import com.karson.common.response.CommonResult;
import com.karson.common.util.RedisUtil;
import com.karson.service.service.RecommendService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

/**
 * @author ZKS
 */
@Slf4j
@RestController
@RequestMapping("/api/recommend")
@Tag(name = "推荐接口")
public class RecommendController {
    @Autowired
    private RecommendService recommendService;
    @Autowired
    private RedisUtil redisUtil;

    @Operation(summary = "热门推荐")
    @GetMapping("/hot")
    public CommonResult getList() {
        return CommonResult.success();
    }
    @Operation(summary = "test")
    @GetMapping("test")
    public CommonResult test() {
        long startTime = System.currentTimeMillis();

        recommendService.getRecommendList(Collections.singletonList(6));

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("执行耗时: " + duration + " ms");

        return CommonResult.success();
    }
    @Operation(summary = "个性化推荐")
    @GetMapping("individuation")
    public CommonResult<List<AlbumResponse>> getIndividuation() {
        int uid = StpUtil.getLoginIdAsInt();
        String key  = RedisConfig.USER_RECOMMEND_KEY + uid;
        List<AlbumResponse> responses =redisUtil.get(key);
        return CommonResult.success(responses);
    }
}
