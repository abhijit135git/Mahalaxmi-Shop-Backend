package com.enterprises.shop.controller;

import com.enterprises.shop.model.AppUser;
import com.enterprises.shop.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserRepo userRepo;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AppUser user) {
        AppUser existing = userRepo.findById(user.getUsername()).orElse(null);

        if (existing != null && existing.getPassword().equals(user.getPassword())) {
            return ResponseEntity.ok("SUCCESS");
        }
        return ResponseEntity.status(401).body("Invalid username or password");
    }

}
