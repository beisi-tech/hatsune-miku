package com.karson.common.dto;

import com.karson.common.response.AlbumResponse;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author ZKS
 */
@Data
public class RecommendCandidateDTO {
    /**
     * 权重集合
     */
    private Map<Integer, Double> weight;
    /**
     * 作品集合
     */
    public List<AlbumResponse> albumResponses;
}
