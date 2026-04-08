package com.studentperf.service;

import com.studentperf.model.Performance;
import com.studentperf.repository.PerformanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class PerformanceService {

    @Autowired
    private PerformanceRepository performanceRepository;

    public List<Performance> getAll() {
        return performanceRepository.findAll();
    }

    public Optional<Performance> getById(Long id) {
        return performanceRepository.findById(id);
    }

    public Performance add(Performance performance) {
        return performanceRepository.save(performance);
    }

    public Performance update(Long id, Performance updated) {
        return performanceRepository.findById(id).map(p -> {
            p.setStudentId(updated.getStudentId());
            p.setSubjectName(updated.getSubjectName());
            p.setSubjectCode(updated.getSubjectCode());
            p.setTerm1(updated.getTerm1());
            p.setTerm2(updated.getTerm2());
            p.setTerm3(updated.getTerm3());
            p.setTerm4(updated.getTerm4());
            p.setSubjectAttendance(updated.getSubjectAttendance());
            return performanceRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Performance record not found: " + id));
    }

    public void delete(Long id) {
        performanceRepository.deleteById(id);
    }

    public List<Performance> getByStudentId(String studentId) {
        return performanceRepository.findByStudentId(studentId);
    }

    public Map<String, Object> getStudentAverage(String studentId) {
        List<Performance> records = performanceRepository.findByStudentId(studentId);
        Map<String, Object> result = new HashMap<>();
        if (records.isEmpty()) {
            result.put("average", 0);
            return result;
        }
        double total = 0;
        int count = 0;
        for (Performance p : records) {
            total += p.getTerm1() + p.getTerm2() + p.getTerm3() + p.getTerm4();
            count += 4;
        }
        result.put("average", Math.round(total / count));
        result.put("subjects", records.size());
        return result;
    }

    public Map<String, Object> getWeakSubject(String studentId) {
        List<Performance> records = performanceRepository.findByStudentId(studentId);
        Map<String, Object> result = new HashMap<>();
        if (records.isEmpty()) {
            result.put("subject", "N/A");
            result.put("average", 0);
            return result;
        }
        Performance weakest = records.stream()
                .min(Comparator.comparingDouble(p -> (p.getTerm1() + p.getTerm2() + p.getTerm3() + p.getTerm4()) / 4.0))
                .orElse(records.get(0));
        result.put("subject", weakest.getSubjectName());
        result.put("average", (weakest.getTerm1() + weakest.getTerm2() + weakest.getTerm3() + weakest.getTerm4()) / 4);
        return result;
    }
}
