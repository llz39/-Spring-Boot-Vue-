package com.novel.mapper;

import com.novel.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper {

    @Select("select * from user where username=#{username}")
    User findByusername(String username);

    @Insert("insert into user(username, password,nickname,role,create_time, update_time)"+
    " values(#{username},#{password},#{nickname},#{role},now(),now())")
    void addUser(String username, String password,String nickname,String role);


    @Update("update user set avatar=#{avatar},update_time=now() where id=1")
    void updateAvatar(String avatarUrl);

    @Select("select * from user where id=#{id}")
    User getUser(Integer id);

    // UserMapper 接口新增
    @Update("update user set " +
            "nickname=#{nickname}, " +
            "email=#{email}, " +
            "password=#{password}, " +
            "avatar=#{avatar}, " +
            "update_time=now() " +
            "where id=#{id}")
    void updateUser(User user);
}
