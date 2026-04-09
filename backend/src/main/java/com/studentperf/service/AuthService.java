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

    public Map<String, Object> signup(String name, String email, String password, String role, String department) {
        Map<String, Object> result = new HashMap<>();

        if (userRepository.existsByEmail(email)) {
            result.put("success", false);
            result.put("message", "Email already registered.");
            return result;
        }

        if (!"student".equals(role)) {
            result.put("success", false);
            result.put("message", "Only student self-registration is allowed. Faculty accounts must be created by an admin.");
            return result;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
        user.setDepartment(department);

        long count = userRepository.findAll().stream().filter(u -> "student".equals(u.getRole())).count();
        String studentId = "STU1-" + String.format("%03d", count + 1);
        user.setStudentId(studentId);
        userRepository.save(user);

        result.put("success", true);
        result.put("studentId", studentId);
        result.put("department", department);
        result.put("message", "Student registered successfully! Your ID: " + studentId);
        return result;
    }

    public Map<String, Object> createFaculty(String adminId, String name, String email, String password, String department) {
        Map<String, Object> result = new HashMap<>();

        if (adminId == null || adminId.isBlank()) {
            result.put("success", false);
            result.put("message", "Admin credentials are required to create a faculty account.");
            return result;
        }

        Optional<User> adminOpt = userRepository.findByEmail(adminId);
        if (adminOpt.isEmpty()) {
            try {
                Long adminLongId = Long.parseLong(adminId);
                adminOpt = userRepository.findById(adminLongId);
            } catch (NumberFormatException ignored) {
            }
        }

        if (adminOpt.isEmpty() || !"admin".equals(adminOpt.get().getRole())) {
            result.put("success", false);
            result.put("message", "Invalid admin credentials. Only admins can create faculty accounts.");
            return result;
        }

        if (userRepository.existsByEmail(email)) {
            result.put("success", false);
            result.put("message", "Email already registered.");
            return result;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("teacher");
        user.setDepartment(department);

        long count = userRepository.findAll().stream().filter(u -> "teacher".equals(u.getRole())).count();
        String facultyId = "FAC-" + String.format("%03d", count + 1);
        user.setFacultyId(facultyId);
        userRepository.save(user);

        result.put("success", true);
        result.put("facultyId", facultyId);
        result.put("message", "Faculty registered successfully! Your ID: " + facultyId);
        return result;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
