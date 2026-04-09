package com.studentperf.controller;

import com.studentperf.model.User;
import com.studentperf.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        return authService.login(body.get("identifier"), body.get("password"));
    }

    @PostMapping("/signup")
    public Map<String, Object> signup(@RequestBody Map<String, String> body) {
        return authService.signup(
                body.get("name"),
                body.get("email"),
                body.get("password"),
                body.get("role"),
                body.get("department")
        );
    }

    @PostMapping("/create-faculty")
    public Map<String, Object> createFaculty(@RequestBody Map<String, String> body) {
        return authService.createFaculty(
                body.get("adminId"),
                body.get("name"),
                body.get("email"),
                body.get("password"),
                body.get("department")
        );
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return authService.getAllUsers();
    }
}
