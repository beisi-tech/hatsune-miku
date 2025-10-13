package com.karson.service.service;

import com.karson.common.model.AlbumAuthor;
import com.baomidou.mybatisplus.extension.service.IService;
import com.karson.common.response.AlbumResponse;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_album_author】的数据库操作Service
* @createDate 2025-08-06 14:08:23
*/
public interface AlbumAuthorService extends IService<AlbumAuthor> {

    List<Integer> getAuthorListWithAlbumId(Integer albumId);

    List<Integer> getAlbumsByAuthorIds(List<Integer> idList);
}
