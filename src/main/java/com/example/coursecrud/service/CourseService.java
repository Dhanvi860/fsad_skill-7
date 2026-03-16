package com.example.coursecrud.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.coursecrud.model.Course;

@Service
public class CourseService {

    Map<Integer, Course> courseMap = new HashMap<>();

    // Add Course
    public Course addCourse(Course course) {
        courseMap.put(course.getCourseId(), course);
        return course;
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseMap.values());
    }

    // Get Course by ID
    public Course getCourseById(int id) {
        return courseMap.get(id);
    }

    // Update Course
    public Course updateCourse(int id, Course course) {
        courseMap.put(id, course);
        return course;
    }

    // Delete Course
    public Course deleteCourse(int id) {
        return courseMap.remove(id);
    }

    // Search by Title
    public List<Course> searchByTitle(String title) {

        List<Course> result = new ArrayList<>();

        for (Course c : courseMap.values()) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                result.add(c);
            }
        }

        return result;
    }
}