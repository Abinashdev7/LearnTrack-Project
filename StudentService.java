package com.airtribe.learntrack.service;
import java.util.ArrayList;
import java.util.List;
import com.airtribe.learntrack.exception.StudentNotFoundException;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentService {

    // Stores all student objects in memory
    private List<Student> students = new ArrayList<>();

    // 1. Add student
    public void addStudent(String firstName,
                           String lastName,
                           String email,
                           String batch) {

        int studentId = IdGenerator.getNextStudentId();

        Student student = new Student(
                studentId,
                firstName,
                lastName,
                email,
                batch
        );

        students.add(student);

        System.out.println("Student added successfully!");
        System.out.println("Generated Student ID: " + studentId);
    }

    // 2. Display all students
    public void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n---- STUDENT LIST ----");

        for (Student student : students) {

            System.out.println(
                    student.getId() + " | " +
                            student.getDisplayName() + " | " +
                            student.getEmail() + " | " +
                            student.getBatch() + " | " +
                            (student.isActive() ? "Active" : "Inactive")
            );
        }
    }

    // 3. Find student by ID
    public Student findStudentById(int studentId) {

        for (Student student : students) {

            if (student.getId() == studentId) {
                return student;
            }
        }

        throw new StudentNotFoundException(
                "Student with ID " + studentId + " not found."
        );
    }

    // 4. Update student
    public void updateStudent(int studentId,
                              String email,
                              String batch) {

        Student student = findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        student.setEmail(email);
        student.setBatch(batch);

        System.out.println("Student updated successfully!");
    }

    // 5. Deactivate student
    public void deactivateStudent(int studentId) {

        Student student = findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        student.setActive(false);

        System.out.println("Student deactivated successfully!");
    }

    // 6. Remove student
    public void removeStudent(int studentId) {

        Student student = findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);

        System.out.println("Student removed successfully!");
    }
}
