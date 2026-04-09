package com.studentperf.service;

import com.studentperf.model.Student;
import com.studentperf.model.User;
import com.studentperf.repository.PerformanceRepository;
import com.studentperf.repository.StudentAssignmentRepository;
import com.studentperf.repository.StudentRepository;
import com.studentperf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PerformanceRepository performanceRepository;
    @Autowired
    private StudentAssignmentRepository studentAssignmentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public Student addStudent(Student student) {
        if (student.getStudentId() != null && !student.getStudentId().isBlank()) {
            Optional<Student> existing = studentRepository.findByStudentId(student.getStudentId());
            if (existing.isPresent()) {
                return updateStudent(existing.get().getId(), student);
            }
        }

        Student saved = studentRepository.save(student);
        refreshStudentSummary(saved);
        return saved;
    }

    public Student updateStudent(Long id, Student updated) {
        return studentRepository.findById(id).map(student -> {
            student.setName(updated.getName());
            student.setEmail(updated.getEmail());
            student.setGrade(updated.getGrade());
            student.setSection(updated.getSection());
            student.setRollNo(updated.getRollNo());
            student.setDepartment(updated.getDepartment());
            student.setAttendance(updated.getAttendance());
            student.setAssignmentsCompleted(updated.getAssignmentsCompleted());
            student.setAssignmentsTotal(updated.getAssignmentsTotal());
            student.setCgpa(updated.getCgpa());
            Student saved = studentRepository.save(student);
            refreshStudentSummary(saved);
            return saved;
        }).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public List<PendingStudentProfile> getPendingStudentProfiles() {
        List<User> studentUsers = userRepository.findByRoleOrderByNameAsc("student");
        Set<String> completedStudentIds = new HashSet<>();

        for (Student student : studentRepository.findAll()) {
            if (student.getStudentId() != null && !student.getStudentId().isBlank()) {
                completedStudentIds.add(student.getStudentId());
            }
        }

        List<PendingStudentProfile> pendingProfiles = new ArrayList<>();

        for (User user : studentUsers) {
            if (user.getStudentId() == null || user.getStudentId().isBlank()) {
                continue;
            }

            if (!completedStudentIds.contains(user.getStudentId())) {
                pendingProfiles.add(new PendingStudentProfile(
                        user.getId(),
                        user.getStudentId(),
                        user.getName(),
                        user.getEmail(),
                        user.getDepartment()
                ));
            }
        }

        return pendingProfiles;
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public void refreshStudentSummary(Student student) {
        if (student.getStudentId() == null || student.getStudentId().isBlank()) {
            return;
        }

        long totalAssignments = studentAssignmentRepository.countByStudentId(student.getStudentId());
        long submittedAssignments = studentAssignmentRepository.countByStudentIdAndSubmittedTrue(student.getStudentId());

        student.setAssignmentsTotal((int) totalAssignments);
        student.setAssignmentsCompleted((int) submittedAssignments);
        student.setCgpa(calculateCgpa(student.getStudentId()));
        studentRepository.save(student);
    }

    public double calculateCgpa(String studentId) {
        var performances = performanceRepository.findByStudentId(studentId);
        if (performances.isEmpty()) {
            return 0.0;
        }

        double totalGradePoints = 0.0;
        for (var performance : performances) {
            double average = (performance.getTerm1() + performance.getTerm2() + performance.getTerm3() + performance.getTerm4()) / 4.0;
            totalGradePoints += toGradePoint(average);
        }

        return Math.round((totalGradePoints / performances.size()) * 100.0) / 100.0;
    }

    private double toGradePoint(double score) {
        if (score >= 90) return 10.0;
        if (score >= 80) return 9.0;
        if (score >= 70) return 8.0;
        if (score >= 60) return 7.0;
        if (score >= 50) return 6.0;
        if (score >= 40) return 5.0;
        return 0.0;
    }
}
