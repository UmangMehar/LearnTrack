package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courses = new ArrayList<>();

    // Add new course
    public void addCourse(Course course) {
        courses.add(course);
    }

    // Get all courses
    public List<Course> getCourses() {
        return courses;
    }

    // Find Course by ID
    public Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course not found with id: " + id);
    }

    // Activate / Deactivate course
    public void setCourseActiveStatus(int id, boolean active) {
        Course c = findCourseById(id);
        c.setActive(active);
    }
}
