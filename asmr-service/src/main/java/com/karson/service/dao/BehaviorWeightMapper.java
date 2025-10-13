package com.karson.service.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.BehaviorWeight;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author ZKS
* @description 针对表【ar_behavior_weight(行为权重配置表)】的数据库操作Mapper
* @createDate 2025-09-21 19:44:00
* @Entity com.karson.common.model.BehaviorWeight
*/
public interface BehaviorWeightMapper extends BaseMapper<BehaviorWeight> {

    IPage<BehaviorWeight> pageList(IPage<BehaviorWeight> behaviorWeightPage);
}




