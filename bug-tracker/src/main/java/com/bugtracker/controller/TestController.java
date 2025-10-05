package com.bugtracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/secure")
    public String securedHello() {
        return "✅ Secured Endpoint Accessed!";
    }

    @GetMapping("/test-open")
    public String testOpen() {
        return "Open works!";
    }
}
