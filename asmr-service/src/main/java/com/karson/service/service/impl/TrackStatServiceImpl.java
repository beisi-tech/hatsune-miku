package com.karson.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.model.TrackStat;
import com.karson.service.service.TrackStatService;
import com.karson.service.dao.TrackStatMapper;
import org.springframework.stereotype.Service;

/**
* @author ZKS
* @description 针对表【ar_track_stat(声音统计)】的数据库操作Service实现
* @createDate 2025-08-14 14:42:37
*/
@Service
public class TrackStatServiceImpl extends ServiceImpl<TrackStatMapper, TrackStat>
    implements TrackStatService{

}




