package com.novel.service;

import com.novel.pojo.Comment;

import java.util.List;

public interface CommentService {

    List<Comment> getCommentsByNovelId(Integer novelId);
    List<Comment> addComment(Comment comment);

    void deleteComment(Integer commentId, Long userId);
}


