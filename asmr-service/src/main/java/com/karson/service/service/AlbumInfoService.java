package com.karson.service.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.AlbumInfo;
import com.karson.common.request.AlbumRequest;
import com.karson.common.request.AlbumSearchRequest;
import com.karson.common.response.AlbumRJCode;
import com.karson.common.response.AlbumResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_album_info(专辑信息)】的数据库操作Service
* @createDate 2025-07-10 13:41:05
*/
public interface AlbumInfoService extends IService<AlbumInfo> {

    IPage<AlbumResponse> pageList(IPage<AlbumResponse> albumResponseIPage, AlbumSearchRequest albumSearchRequest);

    void saveAlbumInfo(AlbumRequest albumInfo);

    AlbumResponse getAlbumInfoById(Integer albumId);

    AlbumResponse getAllAlbumById(Integer albumId);

    void removeByAlbumId(Integer albumId);

    Boolean saveTag(Integer albumId, Integer tagId);

    void editAlbumInfo(AlbumRequest albumRequest);

    List<AlbumRJCode> getAlbumRJCode();
}
