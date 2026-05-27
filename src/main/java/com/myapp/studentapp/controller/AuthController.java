package com.myapp.studentapp.controller;

import com.myapp.studentapp.entity.User;
import com.myapp.studentapp.repository.UserRepository;
import com.myapp.studentapp.security.JwtUtil;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserRepository userRepository;

    private final JwtUtil jwtUtil;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public AuthController(
            UserRepository userRepository,
            JwtUtil jwtUtil
    ) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {

        User existingUser =
                userRepository
                        .findByUsername(user.getUsername())
                        .orElse(null);

        if (existingUser != null) {
            throw new RuntimeException("User already exists");
        }

        user.setPassword(
                encoder.encode(user.getPassword())
        );

        if (user.getRole() == null) {
            user.setRole("USER");
        }

        userRepository.save(user);

        return "Registered Successfully";
    }

    @PostMapping("/login")
    public Map<String, String> loginUser(
            @RequestBody User user
    ) {

        User existingUser =
                userRepository
                        .findByUsername(user.getUsername())
                        .orElseThrow(() ->
                                new RuntimeException("User not found"));

        if (!encoder.matches(
                user.getPassword(),
                existingUser.getPassword()
        )) {
            throw new RuntimeException("Invalid Password");
        }

        String token =
                jwtUtil.generateToken(
                        existingUser.getUsername()
                );

        return Map.of(
                "token", token,
                "role", existingUser.getRole(),
                "username", existingUser.getUsername()
        );
    }
}