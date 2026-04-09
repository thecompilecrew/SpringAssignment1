package com.example.springassignment1;

public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(int id) {
        super("Course with ID " + id + " was not found.");
    }
}