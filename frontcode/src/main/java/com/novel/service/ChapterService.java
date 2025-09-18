package com.novel.service;

import com.novel.pojo.Chapter;

import java.util.List;

public interface ChapterService {
    List<Chapter> getChaptersByNovelId(Integer novelId);

    Chapter getChapter(Integer novelId, Integer chapterNumber);

    int createChapter(Chapter chapter);

    Integer getPrevChapterNumber(Integer novelId, Integer chapterNumber);

    Integer getNextChapterNumber(Integer novelId, Integer chapterNumber);

}
