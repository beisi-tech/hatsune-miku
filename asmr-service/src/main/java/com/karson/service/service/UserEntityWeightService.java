package com.karson.service.service;

import com.karson.common.dto.rabbitmq.UserModelDTO;
import com.karson.common.model.UserEntityWeight;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.request.UserActionRequest;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_user_entity_weight(用户权重记录表（用户画像）)】的数据库操作Service
* @createDate 2025-09-22 14:16:26
*/
public interface UserEntityWeightService extends IService<UserEntityWeight> {
    /**
     * 异步刷新用户兴趣模型
     * @param userModelDTO
     */
    void updateUserInterestWeight(UserModelDTO userModelDTO);


}
