package com.example.itwork.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器，处理默认路径跳转
 */
@Controller
public class HomeController {
    
    /**
     * 处理根路径请求，重定向到首页
     */
    @GetMapping("/")
    public String root() {
        // 重定向到home.html
        return "redirect:/home.html";
    }
    
    /**
     * 处理home路径请求
     */
    @GetMapping("/home")
    public String home() {
        return "redirect:/home.html";
    }
}