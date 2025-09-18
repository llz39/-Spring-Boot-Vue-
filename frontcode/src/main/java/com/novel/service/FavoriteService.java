package com.novel.service;

import com.novel.pojo.Favorite;
import com.novel.pojo.Novel;
import com.novel.pojo.Result;

import java.util.List;

public interface FavoriteService {
    Favorite getFavorite(Favorite favorite);

    Result addFavorite(Favorite favorite);

    List<Novel> getFavoritesByUserId(Integer userId);

    Result deleteFavorite(Integer id, Integer userId);
}
