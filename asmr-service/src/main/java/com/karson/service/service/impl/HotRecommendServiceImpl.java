package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.HotRecommend;
import com.karson.service.service.HotRecommendService;
import com.karson.service.dao.HotRecommendMapper;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_hot_recommend(热门推荐表)】的数据库操作Service实现
* @createDate 2025-10-04 16:33:25
*/
@Service
public class HotRecommendServiceImpl extends ServiceImpl<HotRecommendMapper, HotRecommend>
    implements HotRecommendService{
    @Autowired
    private HotRecommendMapper hotRecommendMapper;

    @Override
    public List<Integer> getLastRecommend() {
        return hotRecommendMapper.getLastRecommend();
    }
}




