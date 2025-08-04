package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.AlbumStat;
import com.karson.service.dao.AlbumStatMapper;
import com.karson.service.service.AlbumStatService;
import org.springframework.stereotype.Service;

@Service
public class AlbumStatServiceImpl extends ServiceImpl<AlbumStatMapper, AlbumStat> implements AlbumStatService {

}
