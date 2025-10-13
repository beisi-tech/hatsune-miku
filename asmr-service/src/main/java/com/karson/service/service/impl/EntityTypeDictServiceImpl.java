package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.EntityTypeDict;
import com.karson.service.service.EntityTypeDictService;
import com.karson.service.dao.EntityTypeDictMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_entity_type_dict(实体类型字典表)】的数据库操作Service实现
* @createDate 2025-09-21 20:13:50
*/
@Service
public class EntityTypeDictServiceImpl extends ServiceImpl<EntityTypeDictMapper, EntityTypeDict>
    implements EntityTypeDictService{
    @Autowired
    private EntityTypeDictMapper entityTypeDictMapper;
    @Override
    public IPage<EntityTypeDict> pageList(IPage<EntityTypeDict> pageParams) {
        return entityTypeDictMapper.pageList(pageParams);
    }
}




