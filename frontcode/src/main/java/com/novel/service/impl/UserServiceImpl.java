package com.novel.service.impl;

import com.novel.mapper.UserMapper;
import com.novel.pojo.Novel;
import com.novel.pojo.User;
import com.novel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByusername(String username) {
        User u = userMapper.findByusername(username);
        return u;
    }

    @Override
    public void register(String username, String password,String nickname,String role) {
        userMapper.addUser(username, password, nickname, role); // 正确顺序
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        userMapper.updateAvatar(avatarUrl);
    }

    @Override
    public User getUser(Integer id) {
        return userMapper.getUser(id);
    }

    @Override
    public void updateUser(User user) {
        User existingUser = userMapper.getUser(user.getId().intValue());
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword(existingUser.getPassword()); // 保留原密码
        }
        userMapper.updateUser(user);
    }
}
