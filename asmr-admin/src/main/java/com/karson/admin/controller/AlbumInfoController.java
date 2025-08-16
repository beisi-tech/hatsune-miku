package com.karson.admin.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.karson.common.model.AlbumInfo;
import com.karson.common.request.AlbumRequest;
import com.karson.common.request.AlbumSearchRequest;
import com.karson.common.request.PageParamRequest;
import com.karson.common.response.AlbumResponse;
import com.karson.common.response.CommonResult;
import com.karson.service.service.AlbumInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/album")
@Tag(name = "专辑管理接口")
public class AlbumInfoController {

    @Autowired
    private AlbumInfoService albumInfoService;

    @Operation(summary = "分页列表")
    @GetMapping("/list")
    public CommonResult<IPage<AlbumResponse>> getList(@ModelAttribute @ParameterObject PageParamRequest pageParamRequest, @ModelAttribute @Validated @ParameterObject AlbumSearchRequest albumSearchRequest) {
        IPage<AlbumResponse> albumResponseIPage = new Page<>(pageParamRequest.getCurrent(), pageParamRequest.getSize());
        IPage<AlbumResponse> userCommonPage =  albumInfoService.pageList(albumResponseIPage,albumSearchRequest);
        return CommonResult.success(userCommonPage);
    }
    @Operation(summary = "专辑新增")
    @PostMapping("/add")
    public CommonResult<String> add(@RequestBody AlbumRequest albumRequest) {
        albumInfoService.saveAlbumInfo(albumRequest);
        return CommonResult.success();
    }
    @Operation(summary = "根据Id获取专辑")
    @GetMapping("/getAlbumById/{id}")
    public CommonResult<AlbumResponse> getAlbumInfoById(@PathVariable("id") Integer albumId) {
        AlbumResponse albumResponse = albumInfoService.getAlbumInfoById(albumId);
        return albumResponse == null ? CommonResult.failed("获取失败") : CommonResult.success(albumResponse);
    }

}
