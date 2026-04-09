package com.studentperf.repository;

import com.studentperf.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByStudentId(String studentId);
    Optional<User> findByFacultyId(String facultyId);
    List<User> findByRoleOrderByNameAsc(String role);
    boolean existsByEmail(String email);
}
