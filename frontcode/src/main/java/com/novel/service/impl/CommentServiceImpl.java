package com.novel.service.impl;


import com.novel.mapper.CommentMapper;
import com.novel.mapper.UserMapper;
import com.novel.pojo.Comment;
import com.novel.pojo.User;
import com.novel.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public List<Comment> getCommentsByNovelId(Integer novelId) {
        return commentMapper.getCommentsByNovelId(novelId);
    }

    @Override
    public List<Comment> addComment(Comment comment) {
        commentMapper.insertComment(comment);
        return getCommentsByNovelId(comment.getNovelId());
    }

//    @Override
//    public void deleteComment(Integer commentId, Long userId) {
//        int rows = commentMapper.deleteComment(commentId, userId);
//        if (rows == 0) throw new RuntimeException("删除失败");
//    }

    @Autowired
    private UserMapper userMapper;

    @Override
    public void deleteComment(Integer commentId, Long userId) {
        // 获取当前用户信息
        User currentUser = userMapper.getUser(userId.intValue());

        if ("ADMIN".equals(currentUser.getRole())) {
            // 管理员直接删除评论
            int rows = commentMapper.deleteCommentAdmin(commentId);
            if (rows == 0) throw new RuntimeException("删除失败");
        } else {
            // 普通用户需要验证用户ID
            int rows = commentMapper.deleteComment(commentId, userId);
            if (rows == 0) throw new RuntimeException("删除失败");
        }
    }

}
