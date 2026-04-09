package com.studentperf.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student_assignments")
public class StudentAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String subjectName;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String dueDate;

    private boolean submitted;
    private String submittedDate;
    private Integer score;

    public StudentAssignment() {}

    public StudentAssignment(String studentId, String subjectName, String title, String dueDate, boolean submitted, String submittedDate, Integer score) {
        this.studentId = studentId;
        this.subjectName = subjectName;
        this.title = title;
        this.dueDate = dueDate;
        this.submitted = submitted;
        this.submittedDate = submittedDate;
        this.score = score;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public boolean isSubmitted() { return submitted; }
    public void setSubmitted(boolean submitted) { this.submitted = submitted; }
    public String getSubmittedDate() { return submittedDate; }
    public void setSubmittedDate(String submittedDate) { this.submittedDate = submittedDate; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
}
