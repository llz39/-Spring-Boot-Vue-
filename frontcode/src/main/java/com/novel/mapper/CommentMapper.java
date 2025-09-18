package com.novel.mapper;

import com.novel.pojo.Comment;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CommentMapper {

    @Insert("INSERT INTO comment(user_id, novel_id, content, create_time) VALUES (#{userId}, #{novelId}, #{content}, NOW())")
    int insertComment(Comment comment);

    @Select("SELECT c.*, u.nickname, u.avatar FROM comment c " +
            "LEFT JOIN user u ON c.user_id = u.id " +
            "WHERE c.novel_id = #{novelId} " +
            "ORDER BY c.create_time DESC")
    List<Comment> getCommentsByNovelId(Integer novelId);

    @Delete("DELETE FROM comment WHERE id = #{commentId} AND user_id = #{userId}")
    int deleteComment(@Param("commentId") Integer commentId, @Param("userId") Long userId);

    @Delete("DELETE FROM comment WHERE id = #{commentId}")
    int deleteCommentAdmin(@Param("commentId") Integer commentId);
}
