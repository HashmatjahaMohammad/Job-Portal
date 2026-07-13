package com.FirstProject.Job_Portal.controller;

import com.FirstProject.Job_Portal.model.User;
import com.FirstProject.Job_Portal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<Object> register(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(400).body("Email already exists");
        }
        User saved = userRepository.save(user);
        return ResponseEntity.status(201).body(saved);
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        return userRepository.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .map(u -> ResponseEntity.ok((Object) Map.of(
                        "message", "Login successful",
                        "id", u.getId(),
                        "name", u.getName(),
                        "role", u.getRole()
                )))
                .orElse(ResponseEntity.status(401).body("Invalid email or password"));
    }
}
