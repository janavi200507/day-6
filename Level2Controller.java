package com.example.dayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level2Controller {

    @GetMapping("/students")
    public String students() {
        return "List of students";
    }

    @GetMapping("/students/active")
    public String activeStudents() {
        return "List of active students";
    }

    @GetMapping("/students/inactive")
    public String inactiveStudents() {
        return "List of inactive students";
    }

    @GetMapping("/students/count")
    public String studentCount() {
        return "Number of students";
    }

    @GetMapping("/products")
    public String products() {
        return "List of products";
    }

    @GetMapping("/products/available")
    public String availableProducts() {
        return "List of available products";
    }

    @GetMapping("/products/out-of-stock")
    public String outOfStockProducts() {
        return "List of out of stock products";
    }

    @GetMapping("/products/count")
    public String productCount() {
        return "Number of products";
    }

    @GetMapping("/books")
    public String books() {
        return "List of books";
    }

    @GetMapping("/books/java")
    public String javaBooks() {
        return "List of Java books";
    }

    @GetMapping("/books/python")
    public String pythonBooks() {
        return "List of Python books";
    }

    @GetMapping("/books/database")
    public String databaseBooks() {
        return "List of database books";
    }

    @GetMapping("/employees")
    public String employees() {
        return "List of employees";
    }

    @GetMapping("/employees/developers")
    public String developers() {
        return "List of developer employees";
    }

    @GetMapping("/employees/trainers")
    public String trainers() {
        return "List of trainer employees";
    }

    @GetMapping("/employees/managers")
    public String managers() {
        return "List of manager employees";
    }

    @GetMapping("/courses")
    public String courses() {
        return "List of courses";
    }

    @GetMapping("/courses/java")
    public String javaCourses() {
        return "List of Java courses";
    }

    @GetMapping("/courses/python")
    public String pythonCourses() {
        return "List of Python courses";
    }

    @GetMapping("/courses/mern")
    public String mernCourses() {
        return "List of MERN courses";
    }
}
