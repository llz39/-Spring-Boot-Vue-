package com.novel.controller;

import com.novel.pojo.Novel;
import com.novel.pojo.Result;
import com.novel.service.NovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/novel")
public class NovelController {

    @Autowired
    private NovelService novelService;

    @GetMapping("/getnovel")
    public Result<List<Novel>> getNovels() {
        List<Novel> novels = novelService.getAllNovels();
        return Result.success(novels);
    }

    @GetMapping("/getnovel/{id}")
    public Result<Novel> getNovelById(@PathVariable Integer id) {
        Novel novel = novelService.getNovel(id);
        return Result.success(novel);
    }


    @PostMapping("/addnovel")
    public Result addNovels(
            @RequestParam int authorid,
            @RequestParam String title,
            @RequestParam(required = false) String coverUrl) { // 允许封面为空

        Novel n = novelService.getTitle(title);
        if (n == null) {
            novelService.addNovel(title, authorid, coverUrl);
            return Result.success("添加成功!");
        } else {
            return Result.fail("书库中已有此书!");
        }
    }

    @DeleteMapping("/deleteNovel")
    public Result deleteNovel(@RequestParam Integer id) {
        int result = novelService.deleteNovel(id);
        if (result > 0) {
            return Result.success("小说下架成功");
        }
        return Result.fail("小说不存在或删除失败");
    }

    @PutMapping("/updatenovel")
    public Result updateNovel(@RequestBody Novel novel) {
        if (novel.getId() == null) {
            return Result.fail("小说ID不能为空！");
        }
        novelService.updateNovel(novel);
        return Result.success("更新成功");
    }

    @GetMapping("/search")
    public Result<List<Novel>> searchNovels(@RequestParam String keyword) {
        List<Novel> results = novelService.searchNovels(keyword);
        return Result.success(results);
    }

    @PostMapping("/createnovel")
    public Result createNovel(
            @RequestParam String title,
            @RequestParam Integer categoryId,
            @RequestParam String description,
            @RequestParam(required = false) MultipartFile cover,
            @RequestParam String authorUrl,
            @RequestParam Integer authorId) {

        // 检查书名是否存在
        if (novelService.getTitle(title) != null) {
            return Result.fail("该书名已存在");
        }

        // 处理封面文件
        String coverUrl = null;
        if (cover != null && !cover.isEmpty()) {
            try {
                String ext = cover.getOriginalFilename().substring(cover.getOriginalFilename().lastIndexOf("."));
                String fileName = UUID.randomUUID() + ext;
                Path path = Paths.get("E:\\novel\\src\\main\\resources\\static\\upload\\" + fileName);
                Files.createDirectories(path.getParent());
                cover.transferTo(path);
                coverUrl = "http://localhost:8080/upload/" + fileName;
            } catch (IOException e) {
                return Result.fail("封面上传失败");
            }
        }

        // 创建小说对象
        Novel novel = new Novel();
        novel.setTitle(title);
        novel.setCategoryId(categoryId);
        novel.setDescription(description);
        novel.setCoverUrl(coverUrl);
        novel.setAuthorId(authorId);
        novel.setAuthorUrl(authorUrl);
        novel.setStatus("SERIALIZING");
        novel.setWordCount(0);
        novel.setViews(0);
        novel.setCreateTime(LocalDateTime.now());
        novel.setUpdateTime(LocalDateTime.now());
        novelService.addNovelWithDetails(novel);
        return Result.success("小说创建成功");
    }


}
