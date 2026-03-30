package com.security.spring_security.service;

import com.security.spring_security.model.User;
import com.security.spring_security.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterUser {
    @Autowired
    UserRepo repo;

   private   BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public User regsiterUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        System.out.println(user.getPassword());

    return repo.save(user);
    }









}
