package com.novel.controller;


import com.novel.pojo.Comment;
import com.novel.pojo.Result;
import com.novel.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/{novelId}/add")
    public Result<List<Comment>> addComment(
            @PathVariable Integer novelId,
            @RequestBody Comment comment // 直接从请求体获取userId
    ) {
        comment.setNovelId(novelId); // 设置小说ID
        return Result.success(commentService.addComment(comment));
    }

    @GetMapping("/{novelId}/comments") // 新增获取评论接口
    public Result<List<Comment>> getComments(@PathVariable Integer novelId) {
        return Result.success(commentService.getCommentsByNovelId(novelId));
    }

    @DeleteMapping("/delete/{commentId}")
    public Result<Void> deleteComment(@PathVariable Integer commentId, @RequestParam Long userId) {
        commentService.deleteComment(commentId, userId);
        return Result.success(null);
    }
}
