package com.studentperf.repository;

import com.studentperf.model.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PerformanceRepository extends JpaRepository<Performance, Long> {
    List<Performance> findByStudentId(String studentId);
    void deleteByStudentId(String studentId);
}
