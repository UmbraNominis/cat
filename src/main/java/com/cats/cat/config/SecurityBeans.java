package com.cats.cat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityBeans {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        // Returns a New Hash for the Same Password every time 
        return new BCryptPasswordEncoder();
    }
}
