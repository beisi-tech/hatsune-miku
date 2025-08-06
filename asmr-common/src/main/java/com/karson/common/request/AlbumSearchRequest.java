package com.karson.common.request;

import com.karson.common.enums.AgeRating;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AlbumSearchRequest {
    @Schema(description = "关键字")
    private String keyword;
    @Schema(description = "作者Id")
    private Integer authorId;
    @Schema(description="年龄分级")
    private AgeRating ageRating;
}
