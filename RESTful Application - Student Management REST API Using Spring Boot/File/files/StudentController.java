package com.student.student_management.controller;

import com.student.student_management.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private Map<Integer, Student> students = new HashMap<>();

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        students.put(student.getId(), student);
        return student;
    }

    @GetMapping
    public Collection<Student> getAllStudents() {
        return students.values();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return students.get(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student student) {
        students.put(id, student);
        return student;
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        students.remove(id);
        return "Student deleted successfully";
    }
}