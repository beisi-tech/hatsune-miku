package com.karson.common.dto;

import java.util.Date;

public interface MyPartSummary {

    int getPartNumber();

    Date getLastModified();

    String getETag();

    long getSize();

}