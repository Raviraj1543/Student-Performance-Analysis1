package com.studentperf.service;

public class PendingStudentProfile {
    private Long userId;
    private String studentId;
    private String name;
    private String email;
    private String department;

    public PendingStudentProfile(Long userId, String studentId, String name, String email, String department) {
        this.userId = userId;
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public Long getUserId() {
        return userId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }
}
