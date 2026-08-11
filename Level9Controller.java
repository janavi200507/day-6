package com.example.dayy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Level9Controller {

    @GetMapping("/api/college")
    public String getCollege() {
        return "College information";
    }

    @GetMapping("/api/college/students")
    public String getCollegeStudents() {
        return "College students list";
    }

    @GetMapping("/api/college/faculty")
    public String getCollegeFaculty() {
        return "College faculty list";
    }

    @PostMapping("/api/college/student")
    public String addCollegeStudent() {
        return "College student added successfully";
    }

    @PutMapping("/api/college/student")
    public String updateCollegeStudent() {
        return "College student updated successfully";
    }

    @DeleteMapping("/api/college/student")
    public String deleteCollegeStudent() {
        return "College student deleted successfully";
    }

    @GetMapping("/api/library/books")
    public String getLibraryBooks() {
        return "Library books list";
    }

    @GetMapping("/api/library/members")
    public String getLibraryMembers() {
        return "Library members list";
    }

    @PostMapping("/api/library/book")
    public String addLibraryBook() {
        return "Library book added successfully";
    }

    @PutMapping("/api/library/book")
    public String updateLibraryBook() {
        return "Library book updated successfully";
    }

    @DeleteMapping("/api/library/book")
    public String deleteLibraryBook() {
        return "Library book deleted successfully";
    }

    @GetMapping("/api/products")
    public String getApiProducts() {
        return "Products list from E-Commerce API";
    }

    @GetMapping("/api/products/available")
    public String getAvailableApiProducts() {
        return "Available products from E-Commerce API";
    }

    @PostMapping("/api/products")
    public String addApiProduct() {
        return "Product added successfully";
    }

    @PutMapping("/api/products")
    public String updateApiProduct() {
        return "Product updated successfully";
    }

    @DeleteMapping("/api/products")
    public String deleteApiProduct() {
        return "Product deleted successfully";
    }

    @GetMapping("/api/food")
    public String getFood() {
        return "Food items list";
    }

    @GetMapping("/api/food/veg")
    public String getVegFood() {
        return "Vegetarian food items list";
    }

    @GetMapping("/api/food/nonveg")
    public String getNonVegFood() {
        return "Non-vegetarian food items list";
    }

    @PostMapping("/api/food")
    public String addFood() {
        return "Food added successfully";
    }

    @PutMapping("/api/food")
    public String updateFood() {
        return "Food updated successfully";
    }

    @DeleteMapping("/api/food")
    public String deleteFood() {
        return "Food deleted successfully";
    }

    @GetMapping("/api/movies")
    public String getMovies() {
        return "Movies list";
    }

    @GetMapping("/api/movies/available")
    public String getAvailableMovies() {
        return "Available movies list";
    }

    @GetMapping("/api/movies/upcoming")
    public String getUpcomingMovies() {
        return "Upcoming movies list";
    }

    @PostMapping("/api/movies")
    public String addMovie() {
        return "Movie added successfully";
    }

    @PutMapping("/api/movies")
    public String updateMovie() {
        return "Movie updated successfully";
    }

    @DeleteMapping("/api/movies")
    public String deleteMovie() {
        return "Movie deleted successfully";
    }
}
