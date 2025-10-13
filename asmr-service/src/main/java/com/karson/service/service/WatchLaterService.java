package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.karson.common.model.WatchLater;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.response.AlbumResponse;
import com.karson.common.response.WatchLaterResponse;

/**
* @author ZKS
* @description 针对表【ar_watch_later】的数据库操作Service
* @createDate 2025-10-12 19:55:18
*/
public interface WatchLaterService extends IService<WatchLater> {

    WatchLaterResponse offsetList(String offset) throws JsonProcessingException;

}
