package com.example.joins.Controller;

import com.example.joins.Model.Department;
import com.example.joins.Model.JoinResultDTO;
import com.example.joins.Model.Student;
import com.example.joins.Service.JoinService;
import com.example.joins.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class JoinController {

    private final JoinService joinService;
    private final com.example.joins.Repository.StudentRepository studentRepository;

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        return ResponseEntity.ok(joinService.addStudent(student));
    }

    @PostMapping("/departments")
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        return ResponseEntity.ok(joinService.addDepartment(department));
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(joinService.getAllStudents());
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable String id) {
        studentRepository.deleteById(id);
        return ResponseEntity.ok("deleted");
    }

    @GetMapping("/departments")
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(joinService.getAllDepartments());
    }

    @GetMapping("/join/inner")
    public ResponseEntity<List<JoinResultDTO>> innerJoin() {
        return ResponseEntity.ok(joinService.innerJoin());
    }

    @GetMapping("/join/left")
    public ResponseEntity<List<JoinResultDTO>> leftJoin() {
        return ResponseEntity.ok(joinService.leftJoin());
    }

    @GetMapping("/join/right")
    public ResponseEntity<List<JoinResultDTO>> rightJoin() {
        return ResponseEntity.ok(joinService.rightJoin());
    }

    @GetMapping("/join/left-excluding")
    public ResponseEntity<List<JoinResultDTO>> leftExcludingJoin() {
        return ResponseEntity.ok(joinService.leftExcludingJoin());
    }

    @GetMapping("/join/cross")
    public ResponseEntity<List<JoinResultDTO>> crossJoin() {
        return ResponseEntity.ok(joinService.crossJoin());
    }
}
