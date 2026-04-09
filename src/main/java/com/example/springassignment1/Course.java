package com.example.springassignment1;

import jakarta.validation.constraints.*;

public class Course {

    private static int idCounter = 1;
    private int id;

    @NotBlank(message = "Course code is required")
    @Pattern(regexp = "^[A-Z]{3}[0-9]{3}$", message = "Course code must follow format e.g. CSC313")
    private String courseCode;

    @NotBlank(message = "Course name is required")
    @Size(min = 3, max = 100, message = "Course name must be between 3 and 100 characters")
    private String courseName;

    @NotBlank(message = "Level is required")
    @Pattern(regexp = "Foundation|Undergraduate|Honours",
            message = "Level must be Foundation, Undergraduate, or Honours")
    private String level;

    @Min(value = 1, message = "Credits must be at least 1")
    @Max(value = 30, message = "Credits cannot exceed 30")
    private int credits;

    public Course() {}

    public Course(String courseCode, String courseName, String level, int credits) {
        this.id = idCounter++;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.level = level;
        this.credits = credits;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
}
