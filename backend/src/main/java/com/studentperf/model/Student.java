package com.studentperf.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String studentId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private String grade;
    private String section;
    private String rollNo;
    private String department;
    private int attendance;
    private int assignmentsCompleted;
    private int assignmentsTotal;
    private Double cgpa;

    public Student() {}

    public Student(String studentId, String name, String email, String grade, String section, String rollNo, String department, int attendance) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.grade = grade;
        this.section = section;
        this.rollNo = rollNo;
        this.department = department;
        this.attendance = attendance;
        this.assignmentsCompleted = 0;
        this.assignmentsTotal = 0;
        this.cgpa = 0.0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public int getAttendance() { return attendance; }
    public void setAttendance(int attendance) { this.attendance = attendance; }
    public int getAssignmentsCompleted() { return assignmentsCompleted; }
    public void setAssignmentsCompleted(int assignmentsCompleted) { this.assignmentsCompleted = assignmentsCompleted; }
    public int getAssignmentsTotal() { return assignmentsTotal; }
    public void setAssignmentsTotal(int assignmentsTotal) { this.assignmentsTotal = assignmentsTotal; }
    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }
}
