package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.CirclesInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author ZKS
* @description 针对表【ar_circles_info(社群信息表)】的数据库操作Service
* @createDate 2025-08-05 17:38:30
*/
public interface CirclesInfoService extends IService<CirclesInfo> {

    IPage<CirclesInfo> pageList(IPage<CirclesInfo> circlesInfoIPage, String keyword);

    Boolean operationWorkCount(Integer id,Integer num,String type);
}
