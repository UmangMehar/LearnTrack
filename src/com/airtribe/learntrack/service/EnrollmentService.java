package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollments = new ArrayList<>();

    // Enroll a student into a course
    public void enrollStudent(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    // Get all enrollments
    public List<Enrollment> getAllEnrollments() {
        return enrollments;
    }

    // Get enrollments by student ID
    public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();

        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                result.add(e);
            }
        }

        if (result.isEmpty()) {
            throw new EntityNotFoundException(
                    "No enrollments found for student id: " + studentId
            );
        }

        return result;
    }

    // Update enrollment status (COMPLETED / CANCELLED)
    public void updateEnrollmentStatus(int enrollmentId, String status) {
        Enrollment enrollment = findById(enrollmentId);
        enrollment.setStatus(status);
    }

    // Find enrollment by ID
    private Enrollment findById(int id) {
        for (Enrollment e : enrollments) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new EntityNotFoundException(
                "Enrollment not found with id: " + id
        );
    }
}

