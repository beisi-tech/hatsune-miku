package com.karson.service.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.WatchLater;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_watch_later】的数据库操作Mapper
* @createDate 2025-10-12 19:55:18
* @Entity com.karson.common.model.WatchLater
*/
public interface WatchLaterMapper extends BaseMapper<WatchLater> {

    List<WatchLater> offsetList(int uid, Integer lastId);

    List<WatchLater> getPageList(IPage<WatchLater> watchLaterPage, int uid);
}




