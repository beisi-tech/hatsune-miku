package com.karson.service.dao;

import com.karson.common.model.SystemRoleMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_system_role_menu(角色菜单关联表)】的数据库操作Mapper
* @createDate 2025-08-19 16:15:51
* @Entity com.karson.common.model.SystemRoleMenu
*/
public interface SystemRoleMenuMapper extends BaseMapper<SystemRoleMenu> {

    List<Integer> getMenuList(Integer id);

    void saveMenuIds(Integer roleId, List<Integer> menuIds);
}




