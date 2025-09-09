package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {
    List<Student> students = new ArrayList<>(
            Arrays.asList(
                    new Student(01, "Murali", "Cloud"),
                    new Student(02, "Sankar", "Spring")
            )
    );

 @GetMapping("/Students")
    public List<Student> getStudents(){
        return students;
    }
    @GetMapping("/token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
     return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("/Students")
    public void addStudent(@RequestBody Student student){
     students.add(student);
    }

    }
