package com.airtribe.learntrack.service;
import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.DuplicateEnrollmentException;
import com.airtribe.learntrack.exception.EnrollmentNotFoundException;
import com.airtribe.learntrack.exception.InvalidEnrollmentException;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {

    private List<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    // Constructor injection
    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    // Enroll a student into a course
    public void enrollStudent(int studentId, int courseId) {

        // These methods throw custom exceptions if IDs are invalid
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        // Validate active student
        if (!student.isActive()) {
            throw new InvalidEnrollmentException(
                    "Cannot enroll inactive student: " + studentId
            );
        }

        // Validate active course
        if (!course.isActive()) {
            throw new InvalidEnrollmentException(
                    "Cannot enroll in inactive course: " + courseId
            );
        }

        // Prevent duplicate active enrollment
        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudentId() == studentId
                    && enrollment.getCourseId() == courseId
                    && enrollment.getStatus().equals("ACTIVE")) {

                throw new DuplicateEnrollmentException(
                        "Student " + studentId
                                + " is already enrolled in course " + courseId
                );
            }
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId
        );

        enrollments.add(enrollment);

        System.out.println("Student enrolled successfully!");
        enrollment.displayEnrollment();
    }

    // Find enrollment by ID
    public Enrollment findEnrollmentById(int enrollmentId) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId() == enrollmentId) {
                return enrollment;
            }
        }

        throw new EnrollmentNotFoundException(
                "Enrollment with ID " + enrollmentId + " not found."
        );
    }

    // View enrollments for a particular student
    public void viewEnrollmentsByStudent(int studentId) {

        Student student = studentService.findStudentById(studentId);

        boolean found = false;

        System.out.println("Enrollments for: " + student.getDisplayName());

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudentId() == studentId) {
                enrollment.displayEnrollment();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No enrollments found for this student.");
        }
    }

    // Mark an active enrollment as completed
    public void markEnrollmentCompleted(int enrollmentId) {

        Enrollment enrollment = findEnrollmentById(enrollmentId);

        if (!enrollment.getStatus().equals("ACTIVE")) {
            throw new InvalidEnrollmentException(
                    "Only active enrollments can be completed."
            );
        }

        enrollment.setStatus("COMPLETED");

        System.out.println("Enrollment marked as completed.");
    }

    // Cancel an active enrollment
    public void cancelEnrollment(int enrollmentId) {

        Enrollment enrollment = findEnrollmentById(enrollmentId);

        if (!enrollment.getStatus().equals("ACTIVE")) {
            throw new InvalidEnrollmentException(
                    "Only active enrollments can be cancelled."
            );
        }

        enrollment.setStatus("CANCELLED");

        System.out.println("Enrollment cancelled successfully.");
    }

    // Display all enrollments
    public void listAllEnrollments() {

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments available.");
            return;
        }

        for (Enrollment enrollment : enrollments) {
            enrollment.displayEnrollment();
        }
    }
}
