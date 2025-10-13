package com.karson.service.dao;

import com.karson.common.model.TrackInfo;
import com.karson.common.response.TrackResponse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_track_info(声音信息)】的数据库操作Mapper
* @createDate 2025-08-14 14:42:37
* @Entity com.karson.service.TrackInfo
*/
public interface TrackInfoMapper extends BaseMapper<TrackInfo> {

    List<TrackResponse> getTrackInfo(Integer albumId);

    List<TrackInfo> getLastDayRecords();

    List<TrackInfo> getTrackByAlbumId(Integer albumId);
}




