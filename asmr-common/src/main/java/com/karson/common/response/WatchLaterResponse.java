package com.karson.common.response;

import com.karson.common.model.AlbumInfo;
import lombok.Data;

import java.util.List;
/**
 * @author ZKS
 */
@Data
public class WatchLaterResponse {

    private CursorPage cursor;

    private List<AlbumInfo> albumInfos;

}
