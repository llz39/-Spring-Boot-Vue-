package com.novel.mapper;

import com.novel.pojo.Favorite;
import com.novel.pojo.Novel;
import com.novel.pojo.Result;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FavoriteMapper {


    @Select("SELECT * from favorite where novel_id=#{novelId} AND user_id = #{userId}")
    Favorite getFavorite(Favorite favorite);

    @Insert("INSERT INTO favorite(user_id, novel_id, create_time) " +
            "VALUES(#{userId}, #{novelId}, now())")
    int addFavorite(Favorite favorite);

    @Select("SELECT COUNT(*) FROM favorite WHERE user_id = #{userId} AND novel_id = #{novelId}")
    int checkFavoriteExists(@Param("userId") Integer userId, @Param("novelId") Integer novelId);

    @Select("SELECT * FROM novel JOIN favorite ON novel.id = favorite.novel_id where favorite.user_id = #{userId}")
    List<Novel> getFavoritesByUserId(@Param("userId") Integer userId);

    @Select("SELECT * FROM favorite WHERE id = #{id}")
    Favorite getFavoriteById(@Param("id") Integer id);

    @Delete("DELETE FROM favorite WHERE id = #{id}")
    int deleteById(@Param("id") Integer id);

}
