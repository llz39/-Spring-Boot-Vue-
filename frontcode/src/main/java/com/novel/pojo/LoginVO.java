package com.novel.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

// LoginVO.java（登录响应专用）
@Data
@AllArgsConstructor
public class LoginVO {
    private String token;
}
