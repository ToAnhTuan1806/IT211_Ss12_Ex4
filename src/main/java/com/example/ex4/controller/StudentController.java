package com.example.ex4.controller;

import com.example.ex4.model.Student;
import com.example.ex4.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        logger.info("Request GET /api/students - getAllStudents");
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        logger.info("Request GET /api/students/{} - getStudentById", id);
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        logger.info("Request POST /api/students - createStudent");
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        logger.info("Request PUT /api/students/{} - updateStudent", id);
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        logger.info("Request DELETE /api/students/{} - deleteStudent", id);
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}