package com.karson.common.request;

import lombok.Data;

@Data
public class FileRequest {
    private String fileName;
    private Long fileSize;
    private String fileType;
    private String fileUrl;
    private String fileId;

}

