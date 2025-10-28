package com.karson.common.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ZKS
 */
@Data
public class FileRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String fileName;
    private Long fileSize;
    private String fileType;
    private String fileUrl;
    private String fileId;

}

