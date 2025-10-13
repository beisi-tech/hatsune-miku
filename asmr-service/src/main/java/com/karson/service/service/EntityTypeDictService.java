package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.EntityTypeDict;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author ZKS
* @description 针对表【ar_entity_type_dict(实体类型字典表)】的数据库操作Service
* @createDate 2025-09-21 20:13:50
*/
public interface EntityTypeDictService extends IService<EntityTypeDict> {

    IPage<EntityTypeDict> pageList(IPage<EntityTypeDict> pageParams);
}
