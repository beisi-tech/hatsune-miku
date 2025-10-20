package com.karson.service.service;

import com.karson.common.request.AlbumRequest;

public interface PersonalizedPushService {

    /**
     * 推入标签库
     * 拿到各个类型标签，构建标签倒排索引
     */
    void pushLabelStockIn(AlbumRequest albumRequest);

    /**
     * 删除标签内视频
     * @param albumRequest
     */
    void deleteLabelStockIn(AlbumRequest albumRequest);

}
