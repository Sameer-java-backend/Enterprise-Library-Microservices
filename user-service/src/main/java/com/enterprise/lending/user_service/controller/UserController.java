package com.enterprise.lending.user_service.controller;

import com.enterprise.lending.user_service.dto.LoginRequest;
import com.enterprise.lending.user_service.entity.User;
import com.enterprise.lending.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest loginRequest){
        return userService.loginUser(loginRequest.getEmail(),loginRequest.getPassword());
    }
}
