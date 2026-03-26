# LearnTrack — Student Course Management System

A menu-driven Java console application for managing students, courses, and enrollments.  
Built as part of the Airtribe Java OOP assignment - March 2026.

---

## Project Structure

```
learntrack/
└── src/
    └── com/airtribe/learntrack/
        ├── Main.java                    # Menu & application entry point
        ├── entity/                      # Core domain classes
        │   ├── Person.java
        │   ├── Student.java
        │   ├── Course.java
        │   └── Enrollment.java
        ├── repository/                  # Data storage layer (in-memory)
        │   ├── StudentRepository.java
        │   ├── CourseRepository.java
        │   └── EnrollmentRepository.java
        ├── service/                     # Business logic layer
        │   ├── StudentService.java
        │   ├── CourseService.java
        │   └── EnrollmentService.java
        ├── exception/                   # Custom exceptions
        │   ├── EntityNotFoundException.java
        │   └── InvalidInputException.java
        ├── util/                        # Helpers
        │   ├── IdGenerator.java
        │   └── InputValidator.java
        ├── constants/                   # Application-wide constants
        │   ├── MenuOptions.java
        │   └── AppConstants.java
        └── enums/                       # Fixed values / states
            ├── EnrollmentStatus.java
            └── CourseStatus.java
```

---

## How to Compile and Run

### Prerequisites

- Java 17 or higher installed (`java --version` to verify)

### Step 1 — Compile

From the `learntrack/` directory:

```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
```

Or compile manually:

```bash
mkdir -p out
javac -d out src/com/airtribe/learntrack/exception/*.java \
             src/com/airtribe/learntrack/util/*.java \
             src/com/airtribe/learntrack/constants/*.java \
             src/com/airtribe/learntrack/enums/*.java \
             src/com/airtribe/learntrack/entity/*.java \
             src/com/airtribe/learntrack/repository/*.java \
             src/com/airtribe/learntrack/service/*.java \
             src/com/airtribe/learntrack/Main.java
```

### Step 2 — Run

```bash
java -cp out com.airtribe.learntrack.Main
```

---

## Features

### Student Management

- Add a new student (with or without email — constructor overloading)
- View all students
- Search by ID or name keyword
- Update student details
- Deactivate / reactivate a student (soft delete)

### Course Management

- Add a new course
- View all courses
- View course details by ID
- Activate / deactivate a course

### Enrollment Management

- Enroll an active student in an active course
- View all enrollments for a student
- View all enrollments for a course
- Mark an enrollment as COMPLETED or CANCELLED
- View all enrollments system-wide

---

## Design Notes

See [`docs/Design_Notes.md`](docs/Design_Notes.md) for a detailed explanation of design decisions.

---

## Author

Built for the Airtribe Java Foundations assignment — LearnTrack v1.0.
