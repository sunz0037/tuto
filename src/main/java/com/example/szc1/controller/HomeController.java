package com.example.szc1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 主页控制器
 */
@RestController
public class HomeController {

    /**
     * 处理根路径请求
     * @return 欢迎信息
     */
    @GetMapping("/")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("<h1>SZC1 用户管理系统</h1><p>API文档: <a href='/api/users'>/api/users</a></p>");
    }
}
