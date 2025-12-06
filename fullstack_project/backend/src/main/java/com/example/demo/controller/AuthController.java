package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req){
        if(userRepository.existsByUsername(req.username())) return ResponseEntity.badRequest().body("Username taken");
        User u = new User(req.username(), passwordEncoder.encode(req.password()));
        userRepository.save(u);
        return ResponseEntity.ok("registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        var userOpt = userRepository.findByUsername(req.username());
        if(userOpt.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        User u = userOpt.get();
        if(!passwordEncoder.matches(req.password(), u.getPassword())) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        // For simplicity, we return a mock token (in production implement JWT properly)
        String token = "MOCK-TOKEN-PLACEHOLDER";
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
