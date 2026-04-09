package com.example.springassignment1;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        // 2 Foundation courses
        courses.add(new Course("CSC111", "Introduction to Programming", "Foundation", 16));
        courses.add(new Course("CSC112", "Computer Literacy", "Foundation", 8));

        // 5 Undergraduate courses
        courses.add(new Course("CSC211", "Data Structures", "Undergraduate", 16));
        courses.add(new Course("CSC212", "Algorithms", "Undergraduate", 16));
        courses.add(new Course("CSC313", "Object-Oriented Programming", "Undergraduate", 16));
        courses.add(new Course("CSC314", "Database Systems", "Undergraduate", 16));
        courses.add(new Course("CSC315", "Operating Systems", "Undergraduate", 16));

        // 4 Honours courses
        courses.add(new Course("CSC411", "Machine Learning", "Honours", 32));
        courses.add(new Course("CSC412", "Advanced Algorithms", "Honours", 32));
        courses.add(new Course("CSC413", "Cloud Computing", "Honours", 32));
        courses.add(new Course("CSC414", "Research Methods", "Honours", 32));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(int id) {
        return courses.stream().filter(c -> c.getId() == id).findFirst();
    }

    public Course save(Course course) {
        courses.add(course);
        return course;
    }

    public Optional<Course> update(int id, Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == id) {
                updatedCourse.setId(id);
                courses.set(i, updatedCourse);
                return Optional.of(updatedCourse);
            }
        }
        return Optional.empty();
    }

    public boolean delete(int id) {
        return courses.removeIf(c -> c.getId() == id);
    }
}
