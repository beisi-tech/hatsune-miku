package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.ArAlbumTag;
import com.karson.service.service.AlbumTagsService;
import com.karson.service.dao.AlbumTagsMapper;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_album_tags】的数据库操作Service实现
* @createDate 2025-07-28 15:25:53
*/
@Service
public class AlbumTagsServiceImpl extends ServiceImpl<AlbumTagsMapper, ArAlbumTag>
    implements AlbumTagsService{

}




