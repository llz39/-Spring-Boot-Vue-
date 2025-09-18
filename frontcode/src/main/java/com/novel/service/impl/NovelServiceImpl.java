package com.novel.service.impl;
import com.novel.mapper.NovelMapper;
import com.novel.pojo.Novel;
import com.novel.service.NovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class NovelServiceImpl implements NovelService {

    @Autowired
    private NovelMapper novelMapper;

    @Override
    public Novel getTitle(String title) {
        Novel novel = novelMapper.getTitle(title);
        return novel;
    }

    @Override
    public void addNovel(String title, int authorid, String coverUrl) {
        novelMapper.addNovel(title, authorid, coverUrl);
    }

    @Override
    public void updateNovel(Novel novel) {
        novelMapper.updateNovel(novel);
    }

    @Override
    public List<Novel> getAllNovels() {
        return novelMapper.getAllNovels();
    }

    @Override
    public Novel getNovel(Integer id) {
        return novelMapper.getNovel(id);
    }

    @Override
    public List<Novel> searchNovels(String keyword) {
        return novelMapper.searchNovels(keyword);
    }

    @Override
    public void addNovelWithDetails(Novel novel) {
        novelMapper.insertNovel(novel);
    }

    @Override
    public int deleteNovel(Integer id) {
        return novelMapper.deleteNovel(id);
    }


}
