package com.security.spring_security.controller;

import com.security.spring_security.model.User;
import com.security.spring_security.service.JwtService;
import com.security.spring_security.service.RegisterUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userRegistrationController {
@Autowired
    RegisterUser userService;

@Autowired
AuthenticationManager authenticationManager;
@Autowired
    JwtService jwtService;


@PostMapping("/register")
    public User registerUser (@RequestBody User user ) {

    return userService.regsiterUser(user);

}
        @PostMapping("/login")
                public String login(@RequestBody User user){
            Authentication authentication= authenticationManager.authenticate
                    (new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));

        if (authentication.isAuthenticated()==true){
            return jwtService.generateToken(user.getUserName());
        }else{
            return "user is not logged in";
        }

    }



}
