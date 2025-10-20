package com.karson.service.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.karson.common.constants.Constants;
import com.karson.common.dto.rabbitmq.TagStatusMessageDTO;
import com.karson.common.model.ActionCounts;
import com.karson.common.model.ArAlbumTag;
import com.karson.common.response.AlbumResponse;
import com.karson.service.dao.AlbumInfoMapper;
import com.karson.service.service.ActionCountsService;
import com.karson.service.service.AlbumInfoService;
import com.karson.service.service.AlbumTagsService;
import com.karson.service.dao.AlbumTagsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

/**
* @author ZKS
* @description 针对表【ar_album_tags】的数据库操作Service实现
* @createDate 2025-07-28 15:25:53
*/
@Service
public class AlbumTagsServiceImpl extends ServiceImpl<AlbumTagsMapper, ArAlbumTag>
    implements AlbumTagsService{
    @Autowired
    private ActionCountsService actionCountsService;
    @Autowired
    private AlbumTagsMapper albumTagsMapper;
    @Autowired
    private AlbumInfoMapper albumInfoMapper;
    @Override
    public void flushTagStatus(TagStatusMessageDTO message) {
        LambdaQueryWrapper<ArAlbumTag> albumTagQueryWrapper = new LambdaQueryWrapper<>();
        albumTagQueryWrapper.eq(ArAlbumTag::getTagId,message.getTagId())
                .eq(ArAlbumTag::getAlbumId,message.getAlbumId());
        ArAlbumTag albumTag = super.getOne(albumTagQueryWrapper);
        if (albumTag.getStatus().equals(Constants.TAG_LOW_ORIGINALITY)){
            // 如果为低原度
            LambdaQueryWrapper<ActionCounts> tagStatQueryWrapper = new LambdaQueryWrapper<>();
            tagStatQueryWrapper.eq(ActionCounts::getBusinessId,message.getTagId())
                    .eq(ActionCounts::getMessageId,message.getAlbumId());
            long count = actionCountsService.count(tagStatQueryWrapper);
            if (count <= 0){
                return;
            }
            ActionCounts actionCounts = actionCountsService.getOne(tagStatQueryWrapper);

            // 最低总票数
            final int THRESHOLD = 20;
            // 总票数
            int totalVotes = actionCounts.getLikeCount() + actionCounts.getDislikeCount();

            // 判断是否超过阈值.
            if (totalVotes >= THRESHOLD) {
                // 计算占比
                double likeRatio = (double) actionCounts.getLikeCount() / totalVotes;
                double disLikeRatio = (double) actionCounts.getDislikeCount() / totalVotes;
                // 取占比最大的
                if (likeRatio >= 0.7) {
                    // 点赞超过70%，刷新状态为“保留”
                    updateTagStatus(message.getAlbumId(), message.getTagId(), Constants.TAG_NORMAL);
                } else if (disLikeRatio >= 0.7) {
                    // 点踩超过70%，刷新状态为“剔除”
                    updateTagStatus(message.getAlbumId(),message.getTagId(),Constants.TAG_REJECT);
                }
            }
        }
    }

    @Override
    public List<Integer> getTagListWithAlbumId(Integer albumId) {
        LambdaQueryWrapper<ArAlbumTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ArAlbumTag::getAlbumId,albumId);
        List<ArAlbumTag> albumTagList = list(queryWrapper);
        return albumTagList.stream().map(ArAlbumTag::getTagId).toList();
    }

    @Override
    public List<Integer> getAlbumsByTagIds(List<Integer> idList) {
        return albumTagsMapper.selectList(
                        new QueryWrapper<ArAlbumTag>()
                                .in("tag_id", idList)
                                .ne("status", Constants.TAG_REJECT)
                ).stream()
                .map(ArAlbumTag::getAlbumId)
                .distinct()
                .toList();
    }
    private void updateTagStatus(Integer albumId, Integer tagId, String tagStatus) {
        LambdaUpdateWrapper<ArAlbumTag> arAlbumTagLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        arAlbumTagLambdaUpdateWrapper.eq(ArAlbumTag::getAlbumId,albumId);
        arAlbumTagLambdaUpdateWrapper.eq(ArAlbumTag::getTagId,tagId);
        arAlbumTagLambdaUpdateWrapper.set(ArAlbumTag::getStatus,tagStatus);
        super.update(arAlbumTagLambdaUpdateWrapper);
    }
}




