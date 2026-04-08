package com.example.assignmentbackend;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        User u = repo.findByEmail(user.getEmail());

        if (u != null && u.getPassword().equals(user.getPassword())) {
            return u;
        }
        return null;
    }
}
