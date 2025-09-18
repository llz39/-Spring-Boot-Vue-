package com.novel.service.impl;

import com.novel.mapper.ChapterMapper;
import com.novel.mapper.NovelMapper;
import com.novel.pojo.Chapter;
import com.novel.pojo.Novel;
import com.novel.service.ChapterService;
import com.novel.service.NovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service

public class ChapterServiceImpl implements ChapterService {

    @Autowired
    private ChapterMapper chapterMapper;

    @Autowired
    private NovelService novelService;


    @Override
    public List<Chapter> getChaptersByNovelId(Integer novelId) {
        return chapterMapper.selectChaptersByNovelId(novelId);
    }

    @Override
    public Chapter getChapter(Integer novelId, Integer chapterNumber) {
        return chapterMapper.selectChapter(novelId,chapterNumber);
    }

    @Override
    public int createChapter(Chapter chapter) {
        return chapterMapper.insertChapter(chapter);
    }

    @Override
    public Integer getPrevChapterNumber(Integer novelId, Integer currentChapterNumber) {
        return chapterMapper.selectPrevChapterNumber(novelId, currentChapterNumber);
    }

    @Override
    public Integer getNextChapterNumber(Integer novelId, Integer currentChapterNumber) {
        return chapterMapper.selectNextChapterNumber(novelId, currentChapterNumber);
    }

}

