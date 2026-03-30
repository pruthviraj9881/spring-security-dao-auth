package com.security.spring_security.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SpringSecurityController {
    @GetMapping("/hello")
public String SecurityController (HttpServletRequest session){
    return "hello"+ session.getSession().getId();
}

@GetMapping("/about")
    public String aboutController(HttpServletRequest session){
    return "this is about controller"+ session.getSession().getId();
}


}
