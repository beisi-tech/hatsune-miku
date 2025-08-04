package com.karson.service.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.SystemRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_system_role(身份管理表)】的数据库操作Mapper
* @createDate 2025-07-04 19:15:17
* @Entity com.karson.common.model.SystemRole
*/
public interface SystemRoleMapper extends BaseMapper<SystemRole> {



    List<String> getRoles(String roleId);

    IPage<SystemRole> getRoleList(IPage<SystemRole> roleIPage);
}




