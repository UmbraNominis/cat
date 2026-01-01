package com.cats.cat.controller;

import com.cats.cat.entity.User;
import com.cats.cat.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class SignupController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SignupController(UserRepository userRepository,
        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/signup")
    public String signupForm() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String username,
        @RequestParam String password) {

        // Create a new User
        User user = new User();
        // Set the Username of our User
        user.setUsername(username);
        // Set the Password to an Encoded Hash
        user.setPassword(passwordEncoder.encode(password));

        // Save the User
        userRepository.save(user);

        // Redirect Login Page
        return "redirect:/login";
    }
}
