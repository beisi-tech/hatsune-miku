package com.karson.common.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
@Data
public class FavoriteRecordRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private List<Integer> folderIds;

    private Integer messageId;
}
