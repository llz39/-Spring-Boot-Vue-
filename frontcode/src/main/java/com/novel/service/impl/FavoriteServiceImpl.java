package com.novel.service.impl;

import com.novel.mapper.FavoriteMapper;
import com.novel.pojo.Favorite;

import com.novel.pojo.Novel;
import com.novel.pojo.Result;
import com.novel.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Override
    public Favorite getFavorite(Favorite favorite) {
        return favoriteMapper.getFavorite(favorite);
    }

    @Override
    public Result addFavorite(Favorite favorite) {

        int count = favoriteMapper.checkFavoriteExists(favorite.getUserId(), favorite.getNovelId());
        if (count > 0) {
            return Result.fail("您已经收藏过该小说！");
        }

        int affectedRows = favoriteMapper.addFavorite(favorite);
        if (affectedRows > 0) {
                return Result.success("收藏成功");
             } else {
                return Result.fail("收藏失败");
            }
        }

    @Override
    public List<Novel> getFavoritesByUserId(Integer userId) {
        return favoriteMapper.getFavoritesByUserId(userId);
    }

    @Override
    public Result deleteFavorite(Integer id, Integer userId) {
        Favorite favorite = favoriteMapper.getFavoriteById(id);
        if (favorite == null) {
            return Result.fail("收藏记录不存在");
        }
        if (!favorite.getUserId().equals(userId)) {
            return Result.fail("无权删除该收藏");
        }
        int affected = favoriteMapper.deleteById(id);
        return affected > 0 ? Result.success("删除成功") : Result.fail("删除失败");
    }

}

