package com.novel.controller;

import com.novel.pojo.Chapter;
import com.novel.pojo.Result;
import com.novel.service.ChapterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/novel")
public class ChapterController {

    @Autowired
    private ChapterService chapterService;

    @GetMapping("/{novelId}/chapters")
    public Result<List<Chapter>> getChapter(@PathVariable Integer novelId){
        List<Chapter> chapters =chapterService.getChaptersByNovelId(novelId);
        return Result.success(chapters);
    }

    @GetMapping("/{novelId}/chapter/{chapterNumber}")
    public Result<Chapter> getChapterContent(@PathVariable Integer novelId, @PathVariable Integer chapterNumber){
        Chapter chapter = chapterService.getChapter(novelId,chapterNumber);
        return Result.success(chapter);
    }

    @PostMapping("/{novelId}/chapters")
    public Result createChapter(@PathVariable Integer novelId, @RequestBody Chapter chapter) {
        // 自动计算当前最大章节号+1
        List<Chapter> chapters = chapterService.getChaptersByNovelId(novelId);
        int nextChapterNumber = chapters.isEmpty() ? 1 : chapters.get(chapters.size()-1).getChapterNumber() + 1;

        chapter.setNovelId(novelId);
        chapter.setChapterNumber(nextChapterNumber);
        chapterService.createChapter(chapter);
        return Result.success(chapter);
    }

    @GetMapping("/{novelId}/chapter/{chapterNumber}/neighbors")
    public Result<Map<String, Integer>> getNeighborChapters(
            @PathVariable Integer novelId,
            @PathVariable Integer chapterNumber
    ) {
        Integer prev = chapterService.getPrevChapterNumber(novelId, chapterNumber);
        Integer next = chapterService.getNextChapterNumber(novelId, chapterNumber);
        Map<String, Integer> data = new HashMap<>();
        data.put("prev", prev);
        data.put("next", next);
        return Result.success(data);
    }

}
