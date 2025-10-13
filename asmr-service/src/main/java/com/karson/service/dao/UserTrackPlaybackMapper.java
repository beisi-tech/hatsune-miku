package com.karson.service.dao;

import com.karson.common.model.UserTrackPlayback;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author ZKS
* @description 针对表【ar_user_track_playback】的数据库操作Mapper
* @createDate 2025-09-28 15:18:52
* @Entity com.karson.common.model.UserTrackPlayback
*/
public interface UserTrackPlaybackMapper extends BaseMapper<UserTrackPlayback> {
    /**
     * 插入或更新单曲完播记录
     * @param record
     */
    void insertOrUpdate(UserTrackPlayback record);

}




