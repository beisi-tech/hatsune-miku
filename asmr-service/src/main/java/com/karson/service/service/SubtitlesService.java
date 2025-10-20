package com.karson.service.service;

import com.karson.common.model.Subtitles;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author ZKS
* @description 针对表【ar_subtitles(字幕文件表)】的数据库操作Service
* @createDate 2025-08-14 14:36:52
*/
public interface SubtitlesService extends IService<Subtitles> {

    Subtitles getSubtitleByTrackId(Integer trackId);
}
