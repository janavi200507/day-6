package com.example.dayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level7Controller {

    @GetMapping("/api/student/all")
    public String apiStudentAll() {
        return "All students from API";
    }

    @GetMapping("/api/student/active")
    public String apiStudentActive() {
        return "Active students from API";
    }

    @GetMapping("/api/student/inactive")
    public String apiStudentInactive() {
        return "Inactive students from API";
    }

    @GetMapping("/api/product/all")
    public String apiProductAll() {
        return "All products from API";
    }

    @GetMapping("/api/product/electronics")
    public String apiProductElectronics() {
        return "Electronics products from API";
    }

    @GetMapping("/api/product/clothing")
    public String apiProductClothing() {
        return "Clothing products from API";
    }

    @GetMapping("/api/employee/all")
    public String apiEmployeeAll() {
        return "All employees from API";
    }

    @GetMapping("/api/employee/developers")
    public String apiEmployeeDevelopers() {
        return "Developer employees from API";
    }

    @GetMapping("/api/employee/testers")
    public String apiEmployeeTesters() {
        return "Tester employees from API";
    }

    @GetMapping("/api/course/all")
    public String apiCourseAll() {
        return "All courses from API";
    }

    @GetMapping("/api/course/java")
    public String apiCourseJava() {
        return "Java courses from API";
    }

    @GetMapping("/api/course/python")
    public String apiCoursePython() {
        return "Python courses from API";
    }

    @GetMapping("/api/course/react")
    public String apiCourseReact() {
        return "React courses from API";
    }

    @GetMapping("/api/orders")
    public String apiOrders() {
        return "List of orders from API";
    }

    @GetMapping("/api/orders/pending")
    public String apiOrdersPending() {
        return "Pending orders from API";
    }

    @GetMapping("/api/orders/completed")
    public String apiOrdersCompleted() {
        return "Completed orders from API";
    }

    @GetMapping("/api/orders/cancelled")
    public String apiOrdersCancelled() {
        return "Cancelled orders from API";
    }
}
