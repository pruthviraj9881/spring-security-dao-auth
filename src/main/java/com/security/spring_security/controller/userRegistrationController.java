package com.security.spring_security.controller;

import com.security.spring_security.model.User;
import com.security.spring_security.service.RegisterUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userRegistrationController {
@Autowired
    RegisterUser userService;

@PostMapping("/register")
    public User registerUser (@RequestBody User user ){

        return userService.regsiterUser(user);

    }



}
