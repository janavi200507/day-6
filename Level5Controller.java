package com.example.dayy.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level5Controller {

    @DeleteMapping("/students")
    public String deleteStudent() {
        return "Student deleted successfully";
    }

    @DeleteMapping("/employees")
    public String deleteEmployee() {
        return "Employee deleted successfully";
    }

    @DeleteMapping("/products")
    public String deleteProduct() {
        return "Product deleted successfully";
    }

    @DeleteMapping("/courses")
    public String deleteCourse() {
        return "Course deleted successfully";
    }

    @DeleteMapping("/books")
    public String deleteBook() {
        return "Book deleted successfully";
    }
}
