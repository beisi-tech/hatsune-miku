package com.karson.service.service;

import com.karson.common.model.SystemRoleMenu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_system_role_menu(角色菜单关联表)】的数据库操作Service
* @createDate 2025-08-19 16:15:51
*/
public interface SystemRoleMenuService extends IService<SystemRoleMenu> {

    void saveMenuIds(Integer roleId, List<Integer> menuIds);
}
