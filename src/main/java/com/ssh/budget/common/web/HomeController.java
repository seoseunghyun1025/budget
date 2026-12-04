package com.ssh.budget.common.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * 가계부 첫 화면을 표시한다.
     */
    @GetMapping("/")
    public String home() {
        return "index";
    }
}
