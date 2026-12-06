# LearnTrack – Student and Course Management System

## Project Overview

LearnTrack is a console-based Student and Course Management System developed using Core Java.

The application allows administrators to manage students, courses, and student enrollments through an interactive menu-driven interface.

The primary objective of this project is to demonstrate Core Java fundamentals, Object-Oriented Programming (OOP), collection framework, exception handling, and modular application development.

## Features

### 1. Student Management
- Add new students.
- Register students with or without an email address.
- View all registered students.
- Search students using their ID.
- Update student information.
- Activate or deactivate students.

### 2. Course Management
- Add new courses.
- View all available courses.
- Search courses using their ID or name.
- Update course information.
- Activate or deactivate courses.
- Prevent duplicate course names.
- Validate course duration.

### 3. Enrollment Management
- Enroll students into courses.
- Validate student and course IDs before enrollment.
- Prevent duplicate active enrollments.
- Prevent inactive students from enrolling.
- Prevent enrollment into inactive courses.
- View enrollments for a particular student.
- Mark enrollments as completed.
- Cancel active enrollments.
- Allow re-enrollment after cancellation.

### 4. Exception Handling
- Custom exceptions for business-related errors.
- Handle invalid student IDs.
- Handle invalid course IDs.
- Handle duplicate enrollments.
- Handle invalid enrollment status transitions.
- Handle invalid menu input.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Core Java | Programming fundamentals |
| OOP | Object-oriented design |
| ArrayList | In-memory data management |
| Scanner | Console input |
| LocalDate | Enrollment date management |
| Exception Handling | Error management |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## Project Structure

```text
LearnTrack/
│
├── src/
│   └── com/
│       └── airtribe/
│           └── learntrack/
│               │
│               ├── entity/
│               │   ├── Person.java
│               │   ├── Student.java
│               │   ├── Trainer.java
│               │   ├── Course.java
│               │   └── Enrollment.java
│               │
│               ├── service/
│               │   ├── StudentService.java
│               │   ├── CourseService.java
│               │   └── EnrollmentService.java
│               │
│               ├── exception/
│               │   ├── StudentNotFoundException.java
│               │   ├── CourseNotFoundException.java
│               │   ├── EnrollmentNotFoundException.java
│               │   ├── DuplicateEnrollmentException.java
│               │   └── InvalidEnrollmentException.java
│               │
│               ├── util/
│               │   └── IdGenerator.java
│               │
│               └── ui/
│                   └── Main.java
│
├── README.md
└── .gitignore
```

## Application Architecture

The application follows a simple layered structure.

### 1. Entity Layer
Contains the application's data model classes.

- `Person`: Base class containing common person information.
- `Student`: Represents a student and extends Person.
- `Trainer`: Represents a trainer and extends Person.
- `Course`: Represents a course.
- `Enrollment`: Represents the relationship between a student and a course.

### 2. Service Layer
Contains the business logic.

- `StudentService`: Handles student-related operations.
- `CourseService`: Handles course-related operations.
- `EnrollmentService`: Handles enrollment-related operations and validations.

### 3. Exception Layer
Contains custom exceptions used to handle application-specific errors.

### 4. Utility Layer
Contains reusable utility classes.

- `IdGenerator`: Generates unique IDs for students, courses, and enrollments during application execution.

### 5. UI Layer
Contains the application entry point.

- `Main`: Displays the menu, accepts user input, invokes service methods, and handles exceptions.

## Core Java Concepts Demonstrated

This project covers the following Core Java concepts:

### Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Inheritance
- Polymorphism
- Method Overriding
- Method Overloading
- Constructor Overloading
- Constructor Chaining using `this()` and `super()`

### Java Fundamentals
- Variables and Data Types
- Static and Instance Variables
- Static Methods
- Conditional Statements
- Loops
- Switch-Case
- Methods and Constructors
- Access Modifiers
- String Handling

### Collection Framework
- List Interface
- ArrayList
- Generics
- Enhanced For Loop
- Adding, retrieving, updating, and removing objects from collections

### Exception Handling
- try-catch
- finally
- throw
- throws
- RuntimeException
- Custom Exceptions
- NumberFormatException

### Other Concepts
- LocalDate
- Scanner
- Constructor Injection
- Separation of Concerns
- CRUD Operations

## Prerequisites

Before running the application, ensure that you have:

- Java Development Kit (JDK 8 or above).
- IntelliJ IDEA or another Java IDE.
- Git (optional, for version control).

No external libraries or database installation is required.

## How to Run the Project

### Option 1: Using IntelliJ IDEA

1. Clone or download the LearnTrack project.
2. Open the project in IntelliJ IDEA.
3. Configure a JDK (Java 8 or above).
4. Navigate to:

   `src/com/airtribe/learntrack/ui/Main.java`

5. Right-click `Main.java`.
6. Select **Run 'Main.main()'**.
7. The LearnTrack console menu will appear.

### Option 2: Using Command Line

From the project root directory, compile all Java files.

**Windows PowerShell:**

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
```

Run the application:

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

**Linux / macOS:**

```bash
javac -d out $(find src -name "*.java")
```

Run the application:

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

## Application Menu

Once the application starts, the following menu is displayed:

```text
======================================
     WELCOME TO LEARNTRACK SYSTEM
======================================

========== LEARNTRACK MENU ==========
1. Add Student
2. List Students
3. Add Course
4. List Courses
5. Enroll Student
6. View Student Enrollments
7. Complete Enrollment
8. Cancel Enrollment
0. Exit
=====================================

Enter your choice:
```

## Sample Application Workflow

A typical application workflow looks like this:

1. Add a student with their personal details.
2. Add a course with its name, description, and duration.
3. Enroll the student into the selected course using their IDs.
4. View the student's enrollments.
5. Mark the enrollment as completed or cancel it.

### Sample Data

**Student**

| Field | Value |
|---|---|
| Student ID | 101 |
| First Name | Rahul |
| Last Name | Sharma |
| Email | rahul@gmail.com |
| Batch | BATCH-01 |

**Course**

| Field | Value |
|---|---|
| Course ID | 501 |
| Course Name | Core Java |
| Description | Java Fundamentals |
| Duration | 8 Weeks |

**Enrollment**

| Field | Value |
|---|---|
| Enrollment ID | 1001 |
| Student ID | 101 |
| Course ID | 501 |
| Status | ACTIVE |


---

**LearnTrack – Simplifying Student and Course Management with Core Java.**
