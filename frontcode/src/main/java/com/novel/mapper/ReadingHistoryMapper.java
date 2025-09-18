package com.novel.mapper;

import com.novel.pojo.Novel;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Set;

@Mapper
public interface ReadingHistoryMapper {


    @Insert("insert into reading_history(user_id, novel_id, last_read_time) " +
            " values(#{userId},#{novelId},now())")
    void addRecent(int userId, int novelId);

    @Select("SELECT novel.* FROM novel " +
            "LEFT JOIN reading_history ON reading_history.novel_id = novel.id " +
            "WHERE user_id = #{userId} " +
            "ORDER BY reading_history.last_read_time DESC " +
            "LIMIT 5")
    List<Novel> getRecentRead(int userId);
    List<Novel> findRecommendations(
            @Param("categoryIds") Set<Integer> categoryIds,
            @Param("authorIds") Set<Integer> authorIds,
            @Param("userId") int userId,
            @Param("limit") int limit
    );
}
