package com.karson.service.service.impl;

import com.karson.service.service.IStatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StatisticFactory {

    @Autowired
    private LikeStatisticService likeService;

    @Autowired
    private DislikeStatisticService dislikeService;

    @Autowired
    private FavoriteStatisticService favoriteService;

    public IStatisticService getStrategy(String type) {
        return switch(type) {
            case "like" -> likeService;
            case "dislike" -> dislikeService;
            case "fav" -> favoriteService;
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}