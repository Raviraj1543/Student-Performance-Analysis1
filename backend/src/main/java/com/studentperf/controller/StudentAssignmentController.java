package com.studentperf.controller;

import com.studentperf.model.StudentAssignment;
import com.studentperf.service.StudentAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class StudentAssignmentController {

    @Autowired
    private StudentAssignmentService studentAssignmentService;

    @GetMapping
    public List<StudentAssignment> getAll() {
        return studentAssignmentService.getAll();
    }

    @GetMapping("/student/{studentId}")
    public List<StudentAssignment> getByStudentId(@PathVariable("studentId") String studentId) {
        return studentAssignmentService.getByStudentId(studentId);
    }

    @PostMapping
    public StudentAssignment create(@RequestBody StudentAssignment assignment) {
        return studentAssignmentService.save(assignment);
    }
}
