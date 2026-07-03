package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DateController {

    @GetMapping("/")
    public String showInvite() {
        return "index";
    }

    @PostMapping("/accept")
    @ResponseBody
    public String acceptDate(@RequestParam String name) {
        System.out.println("ОНА СКАЗАЛА ДА! Имя: " + name);
        return "SUCCESS";
    }
}