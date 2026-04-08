package com.telemedicine.controller;

import com.telemedicine.model.User;
import com.telemedicine.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User u = service.login(user.getEmail(), user.getPassword());
        return (u != null) ? "Login Success" : "Invalid Credentials";
    }
}