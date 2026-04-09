package com.studentperf.service;

import com.studentperf.model.Student;
import com.studentperf.model.StudentAssignment;
import com.studentperf.repository.StudentAssignmentRepository;
import com.studentperf.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentAssignmentService {

    @Autowired
    private StudentAssignmentRepository studentAssignmentRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private StudentService studentService;

    public List<StudentAssignment> getAll() {
        return studentAssignmentRepository.findAll();
    }

    public List<StudentAssignment> getByStudentId(String studentId) {
        return studentAssignmentRepository.findByStudentId(studentId);
    }

    public StudentAssignment save(StudentAssignment assignment) {
        StudentAssignment saved = studentAssignmentRepository.save(assignment);
        refreshStudent(assignment.getStudentId());
        return saved;
    }

    private void refreshStudent(String studentId) {
        studentRepository.findByStudentId(studentId).ifPresent(studentService::refreshStudentSummary);
    }
}
