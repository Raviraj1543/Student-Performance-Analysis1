package com.studentperf.controller;

import com.studentperf.model.Performance;
import com.studentperf.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    @Autowired
    private PerformanceService performanceService;

    @GetMapping
    public List<Performance> getAll() {
        return performanceService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Performance> getById(@PathVariable Long id) {
        return performanceService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Performance add(@RequestBody Performance performance) {
        return performanceService.add(performance);
    }

    @PutMapping("/{id}")
    public Performance update(@PathVariable Long id, @RequestBody Performance performance) {
        return performanceService.update(id, performance);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        performanceService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/student/{studentId}")
    public List<Performance> getByStudentId(@PathVariable String studentId) {
        return performanceService.getByStudentId(studentId);
    }

    @GetMapping("/average/{studentId}")
    public Map<String, Object> getStudentAverage(@PathVariable String studentId) {
        return performanceService.getStudentAverage(studentId);
    }

    @GetMapping("/weak/{studentId}")
    public Map<String, Object> getWeakSubject(@PathVariable String studentId) {
        return performanceService.getWeakSubject(studentId);
    }
}
