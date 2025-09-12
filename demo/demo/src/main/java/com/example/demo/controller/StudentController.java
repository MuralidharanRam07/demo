package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.repo.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    // Public endpoint (no token required)
    @GetMapping("/public")
    public String publicApi() {
        return "Hello! This is a PUBLIC API (No login needed)";
    }

    // Secure endpoint (token required)
    @GetMapping("/secure")
    public String secureApi() {
        return "This is a SECURE API - You are authenticated!";
    }

    // Fetch all students (secure)
    @GetMapping
    public List<Student> getStudents() {
        return repo.findAll();
    }

    // Add new student (secure)
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return repo.save(student);
    }
}
