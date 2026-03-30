package com.security.spring_security.service;

import com.security.spring_security.model.User;
import com.security.spring_security.model.UserPrincipal;
import com.security.spring_security.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService
        implements org.springframework.security.core.userdetails.UserDetailsService {
@Autowired
    private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepo.findByUserName(username);
        if(username==null){
            System.out.println("error 404 not found");
            throw new UsernameNotFoundException("error 404 not found");
        }


        return new UserPrincipal(user);
    }
}
