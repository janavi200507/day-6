package com.example.dayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level8Controller {

    @GetMapping("/api/student")
    public String getStudent() {
        return "GET student from API";
    }

    @PostMapping("/api/student")
    public String postStudent() {
        return "POST student from API";
    }

    @PutMapping("/api/student")
    public String putStudent() {
        return "PUT student from API";
    }

    @DeleteMapping("/api/student")
    public String deleteStudent() {
        return "DELETE student from API";
    }

    @GetMapping("/api/employee")
    public String getEmployee() {
        return "GET employee from API";
    }

    @PostMapping("/api/employee")
    public String postEmployee() {
        return "POST employee from API";
    }

    @PutMapping("/api/employee")
    public String putEmployee() {
        return "PUT employee from API";
    }

    @DeleteMapping("/api/employee")
    public String deleteEmployee() {
        return "DELETE employee from API";
    }

    @GetMapping("/api/product")
    public String getProduct() {
        return "GET product from API";
    }

    @PostMapping("/api/product")
    public String postProduct() {
        return "POST product from API";
    }

    @PutMapping("/api/product")
    public String putProduct() {
        return "PUT product from API";
    }

    @DeleteMapping("/api/product")
    public String deleteProduct() {
        return "DELETE product from API";
    }

    @GetMapping("/api/order")
    public String getOrder() {
        return "GET order from API";
    }

    @PostMapping("/api/order")
    public String postOrder() {
        return "POST order from API";
    }

    @PutMapping("/api/order")
    public String putOrder() {
        return "PUT order from API";
    }

    @DeleteMapping("/api/order")
    public String deleteOrder() {
        return "DELETE order from API";
    }

    @GetMapping("/api/course")
    public String getCourse() {
        return "GET course from API";
    }

    @PostMapping("/api/course")
    public String postCourse() {
        return "POST course from API";
    }

    @PutMapping("/api/course")
    public String putCourse() {
        return "PUT course from API";
    }

    @DeleteMapping("/api/course")
    public String deleteCourse() {
        return "DELETE course from API";
    }
}
