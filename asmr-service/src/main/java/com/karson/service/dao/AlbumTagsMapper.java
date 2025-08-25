package com.karson.service.dao;

import com.karson.common.model.ArAlbumTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author ZKS
* @description 针对表【ar_album_tags】的数据库操作Mapper
* @createDate 2025-07-28 15:25:53
* @Entity com.karson.service.AlbumTags
*/
public interface AlbumTagsMapper extends BaseMapper<ArAlbumTag> {

    List<Integer> getList(Integer albumId);
}




