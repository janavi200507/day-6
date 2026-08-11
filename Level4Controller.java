package com.example.dayy.controller;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level4Controller {

    @PutMapping("/students")
    public String updateStudent() {
        return "Student updated successfully";
    }

    @PutMapping("/employees")
    public String updateEmployee() {
        return "Employee updated successfully";
    }

    @PutMapping("/products")
    public String updateProduct() {
        return "Product updated successfully";
    }

    @PutMapping("/courses")
    public String updateCourse() {
        return "Course updated successfully";
    }

    @PutMapping("/books")
    public String updateBook() {
        return "Book updated successfully";
    }
}
