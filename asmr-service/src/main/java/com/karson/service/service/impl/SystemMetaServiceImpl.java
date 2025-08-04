package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.SystemMeta;
import com.karson.service.service.SystemMetaService;
import com.karson.service.dao.SystemMetaMapper;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_system_meta(路由扩展属性表)】的数据库操作Service实现
* @createDate 2025-07-29 21:46:58
*/
@Service
public class SystemMetaServiceImpl extends ServiceImpl<SystemMetaMapper, SystemMeta>
    implements SystemMetaService{

}




