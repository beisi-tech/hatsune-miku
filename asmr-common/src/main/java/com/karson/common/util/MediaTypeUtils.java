package com.karson.common.util;

import org.apache.tika.Tika;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MediaTypeUtils {

    private static final Tika tika = new Tika();

    /**
     * 判断远程文件是否为音频
     */
    public static boolean isAudioFile(String fileUrl) throws Exception {
        try (InputStream inputStream = openStream(fileUrl)) {
            String mimeType = tika.detect(inputStream);
            return mimeType != null && mimeType.startsWith("audio");
        }
    }

    /**
     * 判断远程文件是否为字幕
     */
    public static boolean isSubtitleFile(String fileUrl) throws Exception {
        try (InputStream inputStream = openStream(fileUrl)) {
            String mimeType = tika.detect(inputStream);
            return isSubtitleMimeType(mimeType);
        }
    }

    private static boolean isSubtitleMimeType(String mimeType) {
        if (mimeType == null) return false;
        switch (mimeType) {
            case "application/x-subrip": // srt
            case "application/x-ass":    // ass
            case "text/plain":           // lrc/txt
                return true;
            default:
                return false;
        }
    }

    /**
     * 打开远程 URL 流
     */
    private static InputStream openStream(String fileUrl) throws Exception {
        URL url = new URL(fileUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(10000);
        conn.setRequestMethod("GET");
        return conn.getInputStream();
    }
}
