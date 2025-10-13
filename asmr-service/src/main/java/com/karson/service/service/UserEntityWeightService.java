package com.karson.service.service;

import com.karson.common.model.UserEntityWeight;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_entity_weight(用户权重记录表（用户画像）)】的数据库操作Service
* @createDate 2025-09-22 14:16:26
*/
public interface UserEntityWeightService extends IService<UserEntityWeight> {

    void computedWeight(Integer uid, String actionType, Integer messageId, boolean hasAction);

    /**
     * 异步同步数据库
     * @param userEntityWeight
     * @return
     */
    Boolean asyncCache(List<UserEntityWeight> userEntityWeight);


}
