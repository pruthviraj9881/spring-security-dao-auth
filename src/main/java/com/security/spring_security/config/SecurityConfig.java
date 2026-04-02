package com.security.spring_security.config;

import jakarta.servlet.Filter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Autowired
    UserDetailsService userDetailsService;
    @Autowired
    JwtFilter jwtFilter;


 @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

     httpSecurity.csrf(customizer->customizer.disable());
     httpSecurity.authorizeHttpRequests(aut->aut
             // Match any endpoint starting with /reg (e.g., /register, /registration)
             .requestMatchers("/register","/login").permitAll()
             .anyRequest().authenticated());
     httpSecurity.sessionManagement(session->session.sessionCreationPolicy
             (SessionCreationPolicy.STATELESS))
             .addFilterBefore((Filter) jwtFilter, UsernamePasswordAuthenticationFilter.class)
     ;




     return httpSecurity.build();



    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService) ;
//        provider.setUserDetailsService(userDetailsService);   // DB se user fetch karega
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));       // password match karega
        return provider;


    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
     return config.getAuthenticationManager();
    }


}




//    @Bean
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user = User.withDefaultPasswordEncoder()
//                .username("pruthvi")
//                .password("1234")
//                .roles("admin")
//                .build();
//
//        UserDetails user1 = User.withDefaultPasswordEncoder()
//                .username("aish")
//                .password("1234")
//                .roles("admin")
//                .build();
//
//
//        return new InMemoryUserDetailsManager(user,user1);



