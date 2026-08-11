package com.example.dayy.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level3Controller {

    @PostMapping("/students")
    public String addStudent() {
        return "Student added successfully";
    }

    @PostMapping("/employees")
    public String addEmployee() {
        return "Employee created successfully";
    }

    @PostMapping("/products")
    public String addProduct() {
        return "Product added successfully";
    }

    @PostMapping("/courses")
    public String addCourse() {
        return "Course created successfully";
    }

    @PostMapping("/books")
    public String addBook() {
        return "Book added successfully";
    }
}
