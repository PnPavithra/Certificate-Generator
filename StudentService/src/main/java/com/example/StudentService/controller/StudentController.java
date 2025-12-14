package com.example.StudentService.controller;

import com.example.StudentService.entity.Student;
import com.example.StudentService.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    // Create student
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        Student saved = repo.save(student);
        return ResponseEntity.ok(saved);
    }

    // Get all students
    @GetMapping
    public List<Student> getAll() {
        return repo.findAll();
    }

    // Get by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        Optional<Student> s = repo.findById(id);
        return s.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete (optional)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id))
            return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return repo.findById(id).map(student -> {
            student.setName(studentDetails.getName());
            student.setEmail(studentDetails.getEmail());
            student.setCollege(studentDetails.getCollege());
            student.setCourse(studentDetails.getCourse());
            Student updatedStudent = repo.save(student);
            return ResponseEntity.ok(updatedStudent);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
