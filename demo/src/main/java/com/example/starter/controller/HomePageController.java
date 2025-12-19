package com.example.starter.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomePageController {
    @GetMapping("public/health")
    public String Greeting(){
        return "hello"  ;
    }
    @PostMapping("/api/secure")
    public String AuthGreeting(){
        return "Welcome";
    }
}
