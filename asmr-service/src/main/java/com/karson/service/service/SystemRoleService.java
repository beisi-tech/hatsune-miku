package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.SystemRole;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.response.UserResponse;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_system_role(身份管理表)】的数据库操作Service
* @createDate 2025-07-04 19:11:08
*/
public interface SystemRoleService extends IService<SystemRole> {

    List<String> getPremissionList(String roleId);

    IPage<SystemRole> pageList(IPage<SystemRole> userResponsePage);

    List<Integer> getPremMenuList(Integer id);
}
