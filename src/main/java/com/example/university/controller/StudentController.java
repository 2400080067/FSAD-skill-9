package com.example.university.controller;

import com.example.university.exception.InvalidInputException;
import com.example.university.exception.StudentNotFoundException;
import com.example.university.model.Student;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class StudentController {

    // simple in-memory "database"
    private static final Map<Long, Student> DB = new HashMap<>();
    static {
        DB.put(1L, new Student(1L, "Alice", "alice@example.com"));
        DB.put(2L, new Student(2L, "Bob", "bob@example.com"));
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable("id") Long id) {
        // validation: negative or zero ID is invalid input
        if (id == null || id <= 0) {
            throw new InvalidInputException("Student id must be a positive number");
        }

        Student s = DB.get(id);
        if (s == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        return s;
    }
}
