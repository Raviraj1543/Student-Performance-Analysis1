package com.studentperf.service;

import com.studentperf.model.User;
import com.studentperf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public Map<String, Object> login(String identifier, String password) {
        Map<String, Object> result = new HashMap<>();

        // Find user by email, studentId, or facultyId
        Optional<User> userOpt = userRepository.findByEmail(identifier);
        if (userOpt.isEmpty()) userOpt = userRepository.findByStudentId(identifier);
        if (userOpt.isEmpty()) userOpt = userRepository.findByFacultyId(identifier);

        if (userOpt.isEmpty() || !userOpt.get().getPassword().equals(password)) {
            result.put("success", false);
            result.put("message", "Invalid credentials. Please check your ID/Email and password.");
            return result;
        }

        User user = userOpt.get();
        result.put("success", true);
        result.put("id", user.getId());
        result.put("name", user.getName());
        result.put("email", user.getEmail());
        result.put("role", user.getRole());
        result.put("studentId", user.getStudentId());
        result.put("facultyId", user.getFacultyId());
        result.put("department", user.getDepartment());
        return result;
    }

    public Map<String, Object> signup(String name, String email, String password, String role) {
        Map<String, Object> result = new HashMap<>();

        if (userRepository.existsByEmail(email)) {
            result.put("success", false);
            result.put("message", "Email already registered.");
            return result;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);

        if ("student".equals(role)) {
            long count = userRepository.findAll().stream().filter(u -> "student".equals(u.getRole())).count();
            String studentId = "STU1-" + String.format("%03d", count + 1);
            user.setStudentId(studentId);
            userRepository.save(user);
            result.put("success", true);
            result.put("studentId", studentId);
            result.put("message", "Student registered successfully! Your ID: " + studentId);
        } else if ("teacher".equals(role)) {
            long count = userRepository.findAll().stream().filter(u -> "teacher".equals(u.getRole())).count();
            String facultyId = "FAC-" + String.format("%03d", count + 1);
            user.setFacultyId(facultyId);
            userRepository.save(user);
            result.put("success", true);
            result.put("facultyId", facultyId);
            result.put("message", "Faculty registered successfully! Your ID: " + facultyId);
        } else {
            result.put("success", false);
            result.put("message", "Invalid role.");
        }

        return result;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
