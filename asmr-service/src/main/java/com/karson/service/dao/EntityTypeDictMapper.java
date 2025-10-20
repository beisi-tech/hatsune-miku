package com.karson.service.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.EntityTypeDict;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author ZKS
* @description 针对表【ar_entity_type_dict(实体类型字典表)】的数据库操作Mapper
* @createDate 2025-09-21 20:13:50
* @Entity com.karson.common.model.EntityTypeDict
*/
public interface EntityTypeDictMapper extends BaseMapper<EntityTypeDict> {

    IPage<EntityTypeDict> pageList(IPage<EntityTypeDict> pageParams);
}




