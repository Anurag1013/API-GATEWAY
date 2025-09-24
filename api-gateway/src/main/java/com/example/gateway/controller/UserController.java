package com.example.gateway.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> credentials) {
        return "Bearer sample-jwt-token";
    }

    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> user) {
        return "User registered successfully";
    }
}

