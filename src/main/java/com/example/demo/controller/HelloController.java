package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")   // agar tu sirf http://localhost:8080 kholegi to ye chalega
    public String home() {
        return "Spring Boot is working!";
    }

    @GetMapping("/test")  // agar tu http://localhost:8080/test kholegi to ye chalega
    public String test() {
        return "Test API working!";
    }
}
