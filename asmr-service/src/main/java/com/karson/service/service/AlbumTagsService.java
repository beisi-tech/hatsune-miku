package com.karson.service.service;

import com.karson.common.dto.rabbitmq.TagStatusMessageDTO;
import com.karson.common.model.ArAlbumTag;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.response.AlbumResponse;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_album_tags】的数据库操作Service
* @createDate 2025-07-28 15:25:53
*/
public interface AlbumTagsService extends IService<ArAlbumTag> {

    void flushTagStatus(TagStatusMessageDTO message);

    List<Integer> getTagListWithAlbumId(Integer albumId);

    List<Integer> getAlbumsByTagIds(List<Integer> idList);
}
