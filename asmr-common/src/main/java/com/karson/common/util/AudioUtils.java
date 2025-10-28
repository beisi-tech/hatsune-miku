package com.karson.common.util;

import ws.schild.jave.MultimediaObject;
import ws.schild.jave.info.MultimediaInfo;

import java.net.URL;

public class AudioUtils {

    /**
     * 从音频 URL 提取时长（单位：秒）
     */
    public static Integer getAudioDuration(String url) {
        try {
            MultimediaObject multimediaObject = new MultimediaObject(new URL(url));
            MultimediaInfo info = multimediaObject.getInfo();
            return Math.toIntExact(info.getDuration() / 1000); // 毫秒转秒
        } catch (Exception e) {
            System.err.println("解析音频失败: " + e.getMessage());
            return -1; // 返回负数表示失败
        }
    }
}