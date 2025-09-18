package com.novel.service;

import com.novel.pojo.Novel;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface NovelService {


    Novel getTitle(String title);

    void updateNovel(Novel novel);

    List<Novel> getAllNovels();

    Novel getNovel(Integer id);

    void addNovel(String title, int authorid, String coverUrl);

    List<Novel> searchNovels(String keyword);

    void addNovelWithDetails(Novel novel);

    int deleteNovel(Integer id);

}
