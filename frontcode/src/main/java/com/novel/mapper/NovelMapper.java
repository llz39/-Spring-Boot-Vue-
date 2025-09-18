package com.novel.mapper;

import com.novel.pojo.Novel;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface NovelMapper {

    @Select("select * from novel where title=#{title}")
    Novel getTitle(String title);

    @Insert("insert into novel(title,author_id,cover_url,create_time,update_time) " +
            "values(#{title},#{authorid},#{coverUrl},now(),now())")
    void addNovel(String title, int authorid, String coverUrl);

    void updateNovel(Novel novel);

    @Select("SELECT * FROM novel")
    List<Novel> getAllNovels();

    Novel getNovel(Integer id);

    @Select("select * from novel where title like concat('%',#{keyword},'%')")
    List<Novel> searchNovels(String keyword);

    @Insert("INSERT INTO novel (title, author_id, category_id, description, cover_url,author_url,status, word_count, views, create_time, update_time) " +
            "VALUES (#{title}, #{authorId}, #{categoryId}, #{description}, #{coverUrl},#{authorUrl}, #{status}, #{wordCount}, #{views}, #{createTime}, #{updateTime})")
    void insertNovel(Novel novel);

    @Delete("delete from novel where id=#{id}")
    int deleteNovel(Integer id);

}
