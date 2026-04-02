package com.security.spring_security.config;

import com.security.spring_security.service.JwtService;
import com.security.spring_security.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    JwtService jwtService;
    @Autowired
    UserDetailsService userDetailsService;
    @Autowired
    private ApplicationContext context;

    @Override
    protected void doFilterInternal
            (HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String token=null;
        String userName=null;

        String authHeader= request.getHeader("Authorization");
            //extract token from authheader
            if (authHeader!=null &&authHeader.startsWith("Bearer ")){
               token= authHeader.substring(7);
                //extract username from authheader using token
                userName=jwtService.extractUsername(token);

                // verify stamp - we check whater our user already verified or not
                // in security context- if not authenticated
                if(userName!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                // we fetch real user using userdetails

                  UserDetails userDetails=context.getBean(MyUserDetailsService.class)
                          .loadUserByUsername(userName);


                  // after fetching username we will now validate with authetication using method
                    if(jwtService.validateToken(token,userDetails)){
                        // we will create verified ticket for spring security

                        UsernamePasswordAuthenticationToken authToken=
                                new UsernamePasswordAuthenticationToken(userDetails,null,
                                        userDetails.getAuthorities());

                        //add extra details like ip to service
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                        // make stamp of approval
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }

            }


    }        filterChain.doFilter(request,response);
}
}