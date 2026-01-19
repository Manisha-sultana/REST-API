package com.example.studentapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.studentapi.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {

    List<Student> students = new ArrayList<>();
    private int idCounter = 1;

    @GetMapping
    public List<Student> getStudents() {
        return students;
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        Student newStudent = new Student(idCounter++, student.getName(), student.getCourse());
        students.add(newStudent);
        return newStudent;
    }
}