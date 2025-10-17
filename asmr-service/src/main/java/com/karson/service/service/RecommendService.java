package com.karson.service.service;

import com.karson.common.request.PageParamRequest;
import com.karson.common.response.AlbumResponse;
import com.karson.common.vo.PageVo;

import java.util.List;
import java.util.Map;

/**
 * @author ZKS
 */
public interface RecommendService {
    /**
     *
     * @param uid
     *  @return 推荐候选池 以及对应权重
     */
    List<AlbumResponse> getCandidateAlbums(Integer uid);

    /**
     * 获取推荐作品集
     * @param uid
     * @return 返回推荐作品集
     */
    List<AlbumResponse> getRecommendAlbums(Integer uid);

    void getRecommendList(List<Integer> uid);

    Map<Object, Double> getDayHotRecommendTask();

    void dailySettlement();

    PageVo<AlbumResponse> getHotRecommendList(String period, PageParamRequest pageParamRequest);

    void monthSettlement();

    PageVo<AlbumResponse> getAllHotRank(PageParamRequest pageParamRequest);
}
