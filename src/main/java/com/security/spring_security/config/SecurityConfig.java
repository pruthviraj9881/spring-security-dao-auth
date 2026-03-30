package com.security.spring_security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Autowired
    UserDetailsService userDetailsService;


    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService) ;
//        provider.setUserDetailsService(userDetailsService);   // DB se user fetch karega
        provider.setPasswordEncoder(new BCryptPasswordEncoder());       // password match karega
        return provider;



    }

@Bean
public  SecurityFilterChain securityFilterChain(HttpSecurity http) {
    http.csrf(csrf -> csrf.disable());

    http.authorizeHttpRequests(req ->
            req.anyRequest().authenticated()
    );

    http.httpBasic(Customizer.withDefaults()); // ✅ ADD THIS

    return http.build();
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



