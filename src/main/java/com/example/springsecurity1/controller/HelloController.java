package com.example.springsecurity1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Welcome - No Login Required";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello User - Login Required";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Hello Admin - ADMIN Role Required";
    }
}
