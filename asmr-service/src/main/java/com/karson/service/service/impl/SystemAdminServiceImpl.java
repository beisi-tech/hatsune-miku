package com.karson.service.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.SystemAdmin;
import com.karson.service.dao.SystemAdminMapper;
import com.karson.service.service.SystemAdminService;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_system_admin(后台管理员表)】的数据库操作Service实现
* @createDate 2025-07-03 23:20:16
*/
@Service
public class SystemAdminServiceImpl extends ServiceImpl<SystemAdminMapper, SystemAdmin>
    implements SystemAdminService {

}




