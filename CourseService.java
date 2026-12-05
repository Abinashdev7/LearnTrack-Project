package com.airtribe.learntrack.service;
import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.CourseNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {

    // Store all courses
    private List<Course> courses = new ArrayList<>();

    // 1. Add course
    public void addCourse(String courseName,
                          String description,
                          int durationInWeeks) {

        // Validate course name
        if (courseName == null || courseName.trim().isEmpty()) {
            System.out.println("Course name cannot be empty!");
            return;
        }

        // Validate duration
        if (durationInWeeks <= 0) {
            System.out.println("Duration must be greater than zero!");
            return;
        }

        // Check duplicate course
        if (findCourseByName(courseName.trim()) != null) {
            System.out.println("Course already exists!");
            return;
        }

        int courseId = IdGenerator.getNextCourseId();

        Course course = new Course(
                courseId,
                courseName.trim(),
                description,
                durationInWeeks
        );

        courses.add(course);

        System.out.println("Course added successfully!");
        System.out.println("Generated Course ID: " + courseId);
    }

    // 2. Display all courses
    public void listCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\n---- COURSE LIST ----");

        for (Course course : courses) {
            course.displayCourse();
        }
    }

    // 3. Find course by ID
    public Course findCourseById(int courseId) {

        for (Course course : courses) {

            if (course.getId() == courseId) {
                return course;
            }
        }

        throw new CourseNotFoundException(
                "Course with ID " + courseId + " not found."
        );
    }

    // 4. Find course by name
    public Course findCourseByName(String courseName) {

        for (Course course : courses) {

            if (course.getCourseName()
                    .equalsIgnoreCase(courseName)) {

                return course;
            }
        }

        return null;
    }

    // 5. Update course
    public void updateCourse(int courseId,
                             String description,
                             int durationInWeeks) {

        Course course = findCourseById(courseId);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);

        System.out.println("Course updated successfully!");
    }

    // 6. Deactivate course
    public void deactivateCourse(int courseId) {

        Course course = findCourseById(courseId);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        course.setActive(false);

        System.out.println("Course deactivated successfully!");
    }

    // 7. Activate course
    public void activateCourse(int courseId) {

        Course course = findCourseById(courseId);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        course.setActive(true);

        System.out.println("Course activated successfully!");
    }
}
