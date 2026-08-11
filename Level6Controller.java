package com.example.dayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level6Controller {

    @GetMapping("/api/students")
    public String getStudents() {
        return "Students list from API";
    }

    @PostMapping("/api/students")
    public String createStudent() {
        return "Student added successfully";
    }

    @PutMapping("/api/students")
    public String updateStudent() {
        return "Student updated successfully";
    }

    @DeleteMapping("/api/students")
    public String deleteStudent() {
        return "Student deleted successfully";
    }

    @GetMapping("/api/products")
    public String getProducts() {
        return "Products list from API";
    }

    @PostMapping("/api/products")
    public String createProduct() {
        return "Product added successfully";
    }

    @PutMapping("/api/products")
    public String updateProduct() {
        return "Product updated successfully";
    }

    @DeleteMapping("/api/products")
    public String deleteProduct() {
        return "Product deleted successfully";
    }

    @GetMapping("/api/employees")
    public String getEmployees() {
        return "Employees list from API";
    }

    @PostMapping("/api/employees")
    public String createEmployee() {
        return "Employee created successfully";
    }

    @PutMapping("/api/employees")
    public String updateEmployee() {
        return "Employee updated successfully";
    }

    @DeleteMapping("/api/employees")
    public String deleteEmployee() {
        return "Employee deleted successfully";
    }

    @GetMapping("/api/books")
    public String getBooks() {
        return "Books list from API";
    }

    @PostMapping("/api/books")
    public String createBook() {
        return "Book added successfully";
    }

    @PutMapping("/api/books")
    public String updateBook() {
        return "Book updated successfully";
    }

    @DeleteMapping("/api/books")
    public String deleteBook() {
        return "Book deleted successfully";
    }

    @GetMapping("/api/courses")
    public String getCourses() {
        return "Courses list from API";
    }

    @PostMapping("/api/courses")
    public String createCourse() {
        return "Course created successfully";
    }

    @PutMapping("/api/courses")
    public String updateCourse() {
        return "Course updated successfully";
    }

    @DeleteMapping("/api/courses")
    public String deleteCourse() {
        return "Course deleted successfully";
    }
}
