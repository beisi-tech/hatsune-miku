package com.karson.service.dao;

import com.karson.common.model.HotRecommend;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_hot_recommend(热门推荐表)】的数据库操作Mapper
* @createDate 2025-10-04 16:33:25
* @Entity com.karson.common.model.HotRecommend
*/
public interface HotRecommendMapper extends BaseMapper<HotRecommend> {

    List<Integer> getLastRecommend();
}




