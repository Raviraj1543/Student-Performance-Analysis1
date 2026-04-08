package com.studentperf.model;

import jakarta.persistence.*;

@Entity
@Table(name = "performance")
public class Performance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String subjectName;

    @Column(nullable = false)
    private String subjectCode;

    private int term1;
    private int term2;
    private int term3;
    private int term4;
    private int subjectAttendance;

    public Performance() {}

    public Performance(String studentId, String subjectName, String subjectCode, int term1, int term2, int term3, int term4, int subjectAttendance) {
        this.studentId = studentId;
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
        this.term1 = term1;
        this.term2 = term2;
        this.term3 = term3;
        this.term4 = term4;
        this.subjectAttendance = subjectAttendance;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
    public int getTerm1() { return term1; }
    public void setTerm1(int term1) { this.term1 = term1; }
    public int getTerm2() { return term2; }
    public void setTerm2(int term2) { this.term2 = term2; }
    public int getTerm3() { return term3; }
    public void setTerm3(int term3) { this.term3 = term3; }
    public int getTerm4() { return term4; }
    public void setTerm4(int term4) { this.term4 = term4; }
    public int getSubjectAttendance() { return subjectAttendance; }
    public void setSubjectAttendance(int subjectAttendance) { this.subjectAttendance = subjectAttendance; }
}
