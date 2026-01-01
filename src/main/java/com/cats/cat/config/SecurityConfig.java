package com.cats.cat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        
        http.authorizeHttpRequests(auth -> auth
            // Permit Unauthenticated Users to Access these URLs
            .requestMatchers("/", "/signup", "/login", "/css/**", "/cats", "/h2-console/**", "/images/**")
            .permitAll().anyRequest().authenticated())
        .formLogin(login -> login
            // Set the Login Page
            .loginPage("/login")
            // After a Successful Login send the User to the Cats Page
            .defaultSuccessUrl("/cats")
            .permitAll())
        .logout(logout -> logout
            // After a Successful Logout send the User to the Index Page
            .logoutSuccessUrl("/")
            .permitAll());

        // For H2 and only for production
        http.csrf(csrf -> csrf.disable());
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

}
