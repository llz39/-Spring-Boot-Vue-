package com.novel.controller;


import com.novel.pojo.Favorite;
import com.novel.pojo.Novel;
import com.novel.pojo.Result;
import com.novel.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/novel")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping("/favorite")
    public Result getFavorite(@RequestBody Favorite favorite) {
        Favorite f = favoriteService.getFavorite(favorite);
        return Result.success(f);
    }

    @GetMapping("/favorites")
    public Result getFavorites(@RequestParam Integer userId) {
        List<Novel> favorites = favoriteService.getFavoritesByUserId(userId);
        return Result.success(favorites);
    }

    @PostMapping("/addfavorite")
    public Result addFavorite(@RequestBody Favorite favorite) {
        if (favorite.getNovelId() == null || favorite.getUserId() == null) {
            return Result.fail("用户ID或小说ID不能为空！");
        }
        return favoriteService.addFavorite(favorite);
    }

    @DeleteMapping("/favorite/{id}")
    public Result deleteFavorite(@PathVariable Integer id, @RequestParam Integer userId) {
        return favoriteService.deleteFavorite(id, userId);
    }

}
