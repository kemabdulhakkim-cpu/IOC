package com.ioc.training.studentmanagement.controller;

import com.ioc.training.studentmanagement.dto.StudentRequest;
import com.ioc.training.studentmanagement.model.Student;
import com.ioc.training.studentmanagement.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository students;
    public StudentController(StudentRepository students) { this.students = students; }
    @PostMapping public ResponseEntity<Student> create(@Valid @RequestBody StudentRequest request) {
        Student student = new Student(request.name(), request.email(), request.course(), request.age());
        return ResponseEntity.status(HttpStatus.CREATED).body(students.save(student));
    }
    @GetMapping public List<Student> getAll(@RequestParam(required = false) String name) {
        return (name == null || name.isBlank()) ? students.findAll() : students.findByNameContainingIgnoreCase(name);
    }
    @GetMapping("/{id}") public ResponseEntity<?> getById(@PathVariable String id) {
        return students.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Student not found")));
    }
    @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody StudentRequest request) {
        return students.findById(id).<ResponseEntity<?>>map(student -> {
            student.setName(request.name()); student.setEmail(request.email()); student.setCourse(request.course()); student.setAge(request.age());
            return ResponseEntity.ok(students.save(student));
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Student not found")));
    }
    @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable String id) {
        if (!students.existsById(id)) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Student not found"));
        students.deleteById(id); return ResponseEntity.ok(Map.of("message", "Student deleted successfully"));
    }
}
