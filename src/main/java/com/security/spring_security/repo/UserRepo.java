package com.security.spring_security.repo;

import com.security.spring_security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
    User  findByUserName(String username);
}
