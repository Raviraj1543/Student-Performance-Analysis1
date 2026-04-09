package com.studentperf.repository;

import com.studentperf.model.StudentAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentAssignmentRepository extends JpaRepository<StudentAssignment, Long> {
    List<StudentAssignment> findByStudentId(String studentId);
    long countByStudentId(String studentId);
    long countByStudentIdAndSubmittedTrue(String studentId);
}
