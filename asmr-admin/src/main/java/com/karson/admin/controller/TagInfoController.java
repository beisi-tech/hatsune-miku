package com.karson.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.karson.common.exception.AsmrException;
import com.karson.common.exception.ExceptionCodeEnum;
import com.karson.common.model.SystemRole;
import com.karson.common.model.TagInfo;
import com.karson.common.request.PageParamRequest;
import com.karson.common.request.TagRequest;
import com.karson.common.response.CommonResult;
import com.karson.common.response.TagResponse;
import com.karson.service.service.TagInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Delete;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tag")
@Tag(name = "标签管理接口")
public class TagInfoController {
    @Autowired
    private TagInfoService tagInfoService;

    @Operation(summary = "分页列表")
    @GetMapping("/list")
    public CommonResult<IPage<TagResponse>> getList(@ModelAttribute @ParameterObject PageParamRequest pageParamRequest) {
        IPage<TagResponse> tagInfoIPage = new Page<>(pageParamRequest.getCurrent(), pageParamRequest.getSize());
        IPage<TagResponse> tagInfo =  tagInfoService.pageList(tagInfoIPage);
        return CommonResult.success(tagInfo);
    }
    @Operation(summary = "添加标签")
    @PostMapping("/add")
    public CommonResult<Void> addTag(@RequestBody TagInfo request) {
        TagInfo tag = tagInfoService.getOne(new QueryWrapper<TagInfo>().eq("name", request.getName()));
        if (tag != null) {
            return CommonResult.failed("重复添加标签");
        }
        request.setNum(0);
        boolean save = tagInfoService.save(request);
        return save ? CommonResult.success() : CommonResult.failed();
    }
    @Operation(summary = "更改标签")
    @PutMapping("/update/{id}")
    public CommonResult<Void> update (@PathVariable Integer id ,@RequestBody TagRequest request) {
        if (null == id || id <= 0) throw new AsmrException("id 参数不合法");
        TagInfo tag = tagInfoService.getOne(new QueryWrapper<TagInfo>().eq("name", request.getName()));
        if (tag != null) {
            return CommonResult.failed("已有该标签");
        }
        boolean update = tagInfoService.update(id,request);
        return update ? CommonResult.success() : CommonResult.failed();
    }
    @Operation(summary = "删除标签")
    @DeleteMapping("/delete/{id}")
    public CommonResult<Void> delete (@PathVariable Integer id) {
        boolean flag = tagInfoService.removeById(id);
        return flag ? CommonResult.success() : CommonResult.failed();
    }
    @Operation(summary = "获取标签列表")
    @GetMapping("/getTagList")
    public CommonResult<List<TagInfo>> getTagList(){
        List<TagInfo> list = tagInfoService.list();
        return CommonResult.success(list);
    }

}
