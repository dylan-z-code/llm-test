package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 页面控制器
 *
 * <p>处理页面路由，将根路径重定向到聊天页面。</p>
 */
@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "redirect:/chat.html";
    }
}
