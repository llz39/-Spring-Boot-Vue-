package com.novel.controller;


import com.novel.pojo.Novel;
import com.novel.pojo.Result;
import com.novel.pojo.User;
import com.novel.service.UserService;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result register(@RequestBody Map<String,String> request) {
        String username = request.get("username");
        String password = request.get("password");
        String role = request.get("role");
        String nickname = request.get("nickname");
        System.out.println("接收的 role: " + request.get("role"));
        User user = userService.findByusername(username);
        if (user == null) {
            userService.register(username, password,nickname,role);
            return Result.success("注册成功");
        } else {
            return Result.fail("用户名已存在");
        }
    }

    @PostMapping("/login")
    public Result login(@RequestBody User request){
        String username = request.getUsername();
        String password = request.getPassword();
        User login = userService.findByusername(username);
        if(login!=null&&login.getPassword().equals(password)){
            return Result.success(login);
        }else {
            return Result.fail("用户名不存在或密码错误");
        }
    }

    @PatchMapping("/updateAvatar")
    public Result updateAvatar(@URL String avatarUrl){
         userService.updateAvatar(avatarUrl);
         return Result.success(avatarUrl);
    }

    @PatchMapping("/update")
    public Result<User> updateUser(@RequestBody User user) {
        userService.updateUser(user);
        User updatedUser = userService.getUser(user.getId().intValue());
        return Result.success(updatedUser);
    }

    @GetMapping("/getuser/{id}")
    public Result<User> getUserById(@PathVariable Integer id) {
        User user = userService.getUser(id);
        return Result.success(user);
    }

}
