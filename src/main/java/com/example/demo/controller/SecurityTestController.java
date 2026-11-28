package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SecurityTestController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Welcome! Anyone can access.";
    }

    @GetMapping("/students/hello")
    public String studentHello() {
        return "Welcome! You are logged in.";
    }

    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Welcome Admin!";
    }
}