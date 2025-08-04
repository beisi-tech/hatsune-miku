package com.karson.service.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.karson.common.model.SystemMenu;
import com.karson.common.response.MenusResponse;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_system_menu(系统菜单表)】的数据库操作Mapper
* @createDate 2025-07-04 19:22:33
* @Entity com.karson.service.SystemMenu
*/
public interface SystemMenuMapper extends BaseMapper<SystemMenu> {

    List<MenusResponse> findAllCatalogue();

    List<MenusResponse> findAllMenuList();

    List<MenusResponse> findAllChildListByPid(Integer pid);
}




