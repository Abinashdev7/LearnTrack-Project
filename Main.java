package com.airtribe.learntrack.ui;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.*;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import java.util.Scanner;
import com.airtribe.learntrack.exception.*;

public class Main {
    // Scanner for user input
    private static Scanner scanner = new Scanner(System.in);

    // Create service objects only once
    private static StudentService studentService =
            new StudentService();

    private static CourseService courseService =
            new CourseService();

    private static EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     Welcome to LearnTrack");
        System.out.println(" Student & Course Management");
        System.out.println("================================");
        showMenu();

        scanner.close();
    }

    // Display the main menu
    private static void showMenu() {

        int choice;

        do {

            System.out.println("\n========== LEARNTRACK MENU ==========");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Add Course");
            System.out.println("4. List Courses");
            System.out.println("5. Enroll Student");
            System.out.println("6. View Student Enrollments");
            System.out.println("7. Complete Enrollment");
            System.out.println("8. Cancel Enrollment");
            System.out.println("0. Exit");
            System.out.println("=====================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    studentService.listStudents();
                    break;

                case 3:
                    addCourse();
                    break;

                case 4:
                    courseService.listCourses();
                    break;

                case 5:
                    enrollStudent();
                    break;

                case 6:
                    viewStudentEnrollments();
                    break;

                case 7:
                    completeEnrollment();
                    break;

                case 8:
                    cancelEnrollment();
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using LearnTrack!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }

        } while (choice != 0);
    }

    // Add a new student
    private static void addStudent() {

        System.out.println("\n--- ADD STUDENT ---");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Enter email (optional): ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter batch: ");
        String batch = scanner.nextLine().trim();

        if (firstName.isEmpty()
                || lastName.isEmpty()
                || batch.isEmpty()) {

            System.out.println(
                    "First name, last name and batch cannot be empty."
            );
            return;
        }

        if (email.isEmpty()) {

            studentService.addStudent(
                    firstName,
                    lastName,
                    email,
                    batch
            );

        } else {

            studentService.addStudent(
                    firstName,
                    lastName,
                    email,
                    batch
            );
        }
    }

    // Add a new course
    private static void addCourse() {

        System.out.println("\n--- ADD COURSE ---");

        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine().trim();

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        int duration = readInt(
                "Enter duration in weeks: "
        );

        try {

            courseService.addCourse(
                    courseName,
                    description,
                    duration
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // Enroll a student into a course
    private static void enrollStudent() {

        System.out.println("\n--- ENROLL STUDENT ---");

        int studentId = readInt("Enter student ID: ");
        int courseId = readInt("Enter course ID: ");

        try {

            enrollmentService.enrollStudent(
                    studentId,
                    courseId
            );

        } catch (StudentNotFoundException
                 | CourseNotFoundException
                 | DuplicateEnrollmentException
                 | InvalidEnrollmentException e) {

            System.out.println(
                    "Enrollment failed: " + e.getMessage()
            );
        }
    }

    // View enrollments of a student
    private static void viewStudentEnrollments() {

        System.out.println(
                "\n--- VIEW STUDENT ENROLLMENTS ---"
        );

        int studentId = readInt("Enter student ID: ");

        try {

            enrollmentService.viewEnrollmentsByStudent(
                    studentId
            );

        } catch (StudentNotFoundException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // Mark an enrollment as completed
    private static void completeEnrollment() {

        System.out.println("\n--- COMPLETE ENROLLMENT ---");

        int enrollmentId = readInt(
                "Enter enrollment ID: "
        );

        try {

            enrollmentService.markEnrollmentCompleted(
                    enrollmentId
            );

        } catch (EnrollmentNotFoundException
                 | InvalidEnrollmentException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // Cancel an enrollment
    private static void cancelEnrollment() {

        System.out.println("\n--- CANCEL ENROLLMENT ---");

        int enrollmentId = readInt(
                "Enter enrollment ID: "
        );

        try {

            enrollmentService.cancelEnrollment(
                    enrollmentId
            );

        } catch (EnrollmentNotFoundException
                 | InvalidEnrollmentException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // Read integer input safely
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {

                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input! Please enter a valid number."
                );
            }
        }
    }
}