package com.example.SpringSecurityFirstApp.controller;


import com.example.SpringSecurityFirstApp.model.User;
import com.example.SpringSecurityFirstApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }



}
