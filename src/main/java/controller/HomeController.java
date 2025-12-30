package com.ls.ojt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "✅ Spring Boot is running successfully!";
    }

    @GetMapping("/demo")
    public String demo () {
        return "Welcome team!";
    }

    @GetMapping("/om")
    public String om () {
        return "Hii OP";
    }
}