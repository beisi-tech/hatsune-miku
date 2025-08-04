package com.karson.admin.controller;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.karson.common.model.SystemRole;
import com.karson.common.request.PageParamRequest;
import com.karson.common.request.UserSearchRequest;
import com.karson.common.response.CommonResult;
import com.karson.common.response.UserResponse;
import com.karson.service.service.SystemRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/role")
@Tag(name = "角色管理接口")
public class RoleController {
    @Autowired
    private SystemRoleService systemRoleService;
    @Operation(summary = "分页列表")
    @GetMapping("/list")
    public CommonResult<IPage<SystemRole>> getList(@ModelAttribute @ParameterObject PageParamRequest pageParamRequest) {

        IPage<SystemRole> userResponsePage = new Page<>(pageParamRequest.getCurrent(), pageParamRequest.getSize());
        IPage<SystemRole> userCommonPage =  systemRoleService.pageList(userResponsePage);
        return CommonResult.success(userCommonPage);
    }
    @Operation(summary = "更新角色信息")
    @PutMapping("/update")
    public CommonResult<IPage<SystemRole>> update(@RequestBody @ParameterObject SystemRole systemRole){
        boolean flag = systemRoleService.updateById(systemRole);
        return flag ? CommonResult.success("更新成功") : CommonResult.failed("更新失败");
    }
    @Operation(summary = "分页列表")
    @GetMapping("/getRoleById/{id}")
    public CommonResult<SystemRole> getList(@PathVariable Integer id){
        SystemRole systemRole = systemRoleService.getById(id);
        return CommonResult.success(systemRole);
    }
}
