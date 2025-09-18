package com.novel.mapper;

import com.novel.pojo.Chapter;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChapterMapper {

    @Select("select * from chapter where novel_id=#{novelId} order by chapter_number")
    List<Chapter> selectChaptersByNovelId(Integer novelId);

    @Select("select * from chapter where novel_id=#{novelId} and chapter_number=#{chapterNumber}")
    Chapter selectChapter(Integer novelId, Integer chapterNumber);

    @Insert("INSERT INTO chapter (novel_id, title, content, chapter_number,word_count) " +
            "VALUES (#{novelId}, #{title}, #{content}, #{chapterNumber},#{wordCount})")
    int insertChapter(Chapter chapter);

    @Select("SELECT MAX(chapter_number) FROM chapter WHERE novel_id=#{novelId} AND chapter_number < #{currentChapterNumber}")
    Integer selectPrevChapterNumber(Integer novelId, Integer currentChapterNumber);

    @Select("SELECT MIN(chapter_number) FROM chapter WHERE novel_id=#{novelId} AND chapter_number > #{currentChapterNumber}")
    Integer selectNextChapterNumber(Integer novelId, Integer currentChapterNumber);

}
