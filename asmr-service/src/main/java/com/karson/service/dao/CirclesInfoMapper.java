package com.karson.service.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.karson.common.model.CirclesInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.karson.common.vo.CircleVo;

/**
* @author ZKS
* @description 针对表【ar_circles_info(社群信息表)】的数据库操作Mapper
* @createDate 2025-08-05 17:38:30
* @Entity com.karson.common.model.CirclesInfo
*/
public interface CirclesInfoMapper extends BaseMapper<CirclesInfo> {

    IPage<CirclesInfo> pageList(IPage<CirclesInfo> circlesInfoIPage, String keyword);

    CircleVo getCircleName(Integer circleId);
}




