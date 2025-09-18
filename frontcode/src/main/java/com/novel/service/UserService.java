package com.novel.service;

import com.novel.pojo.Novel;
import com.novel.pojo.User;
import org.hibernate.validator.constraints.URL;


public interface UserService {
    User findByusername(String username);

    void register(String username, String password,String nickname,String role);

    void updateAvatar(@URL String avatarUrl);

    User getUser(Integer id);

    void updateUser(User user);
}
