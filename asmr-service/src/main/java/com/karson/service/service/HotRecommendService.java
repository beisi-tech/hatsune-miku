package com.karson.service.service;

import com.karson.common.model.HotRecommend;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_hot_recommend(热门推荐表)】的数据库操作Service
* @createDate 2025-10-04 16:33:25
*/
public interface HotRecommendService extends IService<HotRecommend> {

    List<Integer> getLastRecommend();
}
