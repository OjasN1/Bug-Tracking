package com.bugtracker.controller;

import com.bugtracker.dto.UserProfileDTO;
import com.bugtracker.model.User;
import com.bugtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/profile")
    public UserProfileDTO getProfile() {
        // 🔐 Get current user's email from the token
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        // 🔍 Find user from DB using email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 📦 Return user info as a clean DTO (no password)
        return new UserProfileDTO(user.getId(),user.getName(), user.getEmail(), user.getRole());
    }
}
