package com.karson.common.response;

import com.karson.common.model.Author;
import lombok.Data;

import java.util.List;

/**
 * @author ZKS
 */
@Data
public class AlbumTrackResponse {

    private Integer id;

    private String title;

    private String coverUrl;

    private List<Author> author;

    private List<TrackResponse> trackInfo;
}
