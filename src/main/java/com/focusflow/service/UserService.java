package com.focusflow.service;

import com.focusflow.model.Dto;
import com.focusflow.model.User;
import com.focusflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(Dto.RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already in use";
        }
        if (userRepository.existsById(request.getUsername())) {
            return "Username already taken";
        }
        User user = new User(
            request.getUsername(),
            request.getEmail(),
            passwordEncoder.encode(request.getPassword())
        );
        userRepository.save(user);
        return "Registration successful";
    }

    public String login(Dto.LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            return "User not found";
        }
        User user = userOpt.get();
        if (!passwordEncoder.matches(request.getPasswordHash(), user.getPasswordHash())) {
            return "Invalid password";
        }
        return "Login successful:" + user.getUsername();
    }
}