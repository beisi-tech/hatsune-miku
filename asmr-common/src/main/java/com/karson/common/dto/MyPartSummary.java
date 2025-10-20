package com.karson.common.dto;

import java.util.Date;

/**
 * @author ZKS
 */
public interface MyPartSummary {

    int getPartNumber();

    Date getLastModified();

    String getETag();

    long getSize();

}