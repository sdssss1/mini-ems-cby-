package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ceshi")
public class TestController {
    @GetMapping("/ceshi")
    public String ceshi(){
        return "ceshixiangmu";
    }
    @PostMapping("/niaiwoma")
    public int ceshi1(){
        return 1;
    }
}
