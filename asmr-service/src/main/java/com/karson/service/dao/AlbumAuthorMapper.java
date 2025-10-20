package com.karson.service.dao;

import com.karson.common.model.AlbumAuthor;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_album_author】的数据库操作Mapper
* @createDate 2025-08-06 14:08:23
* @Entity com.karson.common.model.AlbumAuthor
*/
public interface AlbumAuthorMapper extends BaseMapper<AlbumAuthor> {

    List<Integer> getList(Integer albumId);
}




