package com.example.dayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level1Controller {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/student")
    public String student() {
        return "Welcome to Student Management System";
    }

    @GetMapping("/college")
    public String college() {
        return "Your College Name";
    }

    @GetMapping("/course")
    public String course() {
        return "Java Full Stack Development";
    }

    @GetMapping("/home")
    public String home() {
        return "Welcome to the home page";
    }

    @GetMapping("/about")
    public String about() {
        return "About our Spring Boot application";
    }

    @GetMapping("/contact")
    public String contact() {
        return "Contact us at contact@example.com";
    }

    @GetMapping("/services")
    public String services() {
        return "We offer development and consulting services";
    }

    @GetMapping("/api/company")
    public String company() {
        return "Your Company Name";
    }

    @GetMapping("/api/trainer")
    public String trainer() {
        return "Trainer Name";
    }

    @GetMapping("/api/department")
    public String department() {
        return "Computer Science and Business Systems";
    }

    @GetMapping("/api/location")
    public String location() {
        return "Karnataka";
    }

    @GetMapping("/api/status")
    public String status() {
        return "Server is running successfully";
    }
}
