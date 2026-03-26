package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.DuplicateFormatFlagsException;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final StudentRepository studentRepository    = new StudentRepository();
    private static final CourseRepository courseRepository    = new CourseRepository();
    private static final EnrollmentRepository enrollmentRepository   = new EnrollmentRepository();

    private static final StudentService studentService    = new StudentService(studentRepository);
    private static final CourseService courseService    = new CourseService(courseRepository);
    private static final EnrollmentService enrollmentService    = new EnrollmentService(enrollmentRepository,studentService,courseService);

    private static final Scanner scanner = new Scanner(System.in);

    // ------------------------------------------------------------------ //
    //  Application entry point
    // ------------------------------------------------------------------ //

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════╗");
        System.out.println("║   Welcome to LearnTrack v1.0   ║");
        System.out.println("╚════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Select option: ");
            switch (choice) {
                case 1  -> studentMenu();
                case 2  -> courseMenu();
                case 3  -> enrollmentMenu();
                case 0  -> { System.out.println("Goodbye!"); running = false; }
                default -> System.out.println("[!] Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n┌──────────────────────────────┐");
        System.out.println("│         MAIN MENU            │");
        System.out.println("├──────────────────────────────┤");
        System.out.println("│  1. Student Management       │");
        System.out.println("│  2. Course Management        │");
        System.out.println("│  3. Enrollment Management    │");
        System.out.println("│  0. Exit                     │");
        System.out.println("└──────────────────────────────┘");
    }
    /**
     * Reads an integer from stdin.
     * Returns -1 and prints a message on non-numeric input.
     */
    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[!] Please enter a valid number.");
            return -1;
        }
    }

    /** Reads a trimmed line of text from stdin. */
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // ================================================================== //
    //  STUDENT MENU
    // ================================================================== //

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Student Management ──");
            System.out.println("  1. Add new student");
            System.out.println("  2. View all students");
            System.out.println("  3. Search student by ID");
            System.out.println("  4. Update student");
            System.out.println("  5. Deactivate student");
            System.out.println("  6. Reactivate student");
            System.out.println("  0. Back to main menu");

            int choice = readInt("Select option: ");
            switch (choice) {
                case 1  -> addStudent();
                case 2  -> viewAllStudents();
                case 3  -> searchStudentById();
                case 4  -> updateStudent();
                case 5  -> deactivateStudent();
                case 6  -> reactivateStudent();
                case 0  -> back = true;
                default -> System.out.println("[!] Invalid option.");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n-- Add New Student --");
        String firstName = readString("First name: ");
        String lastName  = readString("Last name:  ");
        String email     = readString("Email:      ");
        String batch     = readString("Batch:      ");
        try {
            Student s = studentService.addStudent(firstName, lastName, email, batch);
            System.out.printf("  [%d] %s | %s | Active: %b%n",
                    s.getId(), s.getDisplayName(), s.getEmail(), s.isActive());
        } catch (InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n-- All Students (" + students.size() + ") --");
        for (Student s : students) {
            System.out.printf("  [%d] %s | %s | Active: %b%n",
                    s.getId(), s.getDisplayName(), s.getEmail(), s.isActive());
        }
    }

    private static void searchStudentById() {
        int id = readInt("Enter student ID: ");
        try {
            Student s = studentService.findStudentById(id);
            System.out.printf("  [%d] %s | %s | Active: %b%n",
                    s.getId(), s.getDisplayName(), s.getEmail(), s.isActive());
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        String firstName = readString("New first name: ");
        String lastName  = readString("New last name:  ");
        String email     = readString("New email:      ");
        String batch     = readString("New batch:      ");
        try {
            studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("[✓] Student updated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        int id = readInt("Enter student ID to deactivate: ");
        try {
            studentService.deactivateStudent(id);
            System.out.println("[✓] Student " + id + " deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void reactivateStudent() {
        int id = readInt("Enter student ID to reactivate: ");
        try {
            studentService.activateStudent(id);
            System.out.println("[✓] Student " + id + " reactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void courseMenu(){
        boolean back=false;
        while(!back){
            System.out.println("\n── Cource Management ──");
            System.out.println("  1. Add new Course");
            System.out.println("  2. View all Course");
            System.out.println("  3. Activate/Deactivate a Course");
            System.out.println("  0. Back to main menu");

            int choice=readInt("Select option");
            switch (choice){
                case 1: addCourse(); break;
                case 2:viewAllCourse(); break;
                case 3:activateOrDeactivateCourse();break;
                case 0:back=true; break;
                default:System.out.println("[!] Invalid option."); break;
            }
        }
    }

    private static void addCourse() {
        System.out.println("\n-- Add New Course --");
        String courseName = readString("Course name: ");
        String description  = readString("Description:  ");
        int durationInWeeks     = readInt("Duration in weeks:  ");
        try {
            Course c = courseService.addCourse(courseName,description,durationInWeeks);
            System.out.println("[✓] Course added: " + c);
        } catch (InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewAllCourse() {
        List<Course> Courses = courseService.listStudents();
        if (Courses.isEmpty()) {
            System.out.println("No Courses found.");
            return;
        }
        System.out.println("\n-- All Courses (" + Courses.size() + ") --");
        for (Course c : Courses) {
            System.out.printf("  [%s] %s | %s | Active: %b%n",
                    c.getCourseName(), c.getDescription(), c.getDurationInWeeks(), c.isActive());
        }
    }

    private static void activateOrDeactivateCourse() {
        int id = readInt("Enter Course ID to deactivate: ");
        try {
            courseService.activateOrDeactivateCourse(id);
            System.out.println("[✓] Course " + id + " deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    // ================================================================== //
    //  ENROLLMENT MENU
    // ================================================================== //

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Enrollment Management ──");
            System.out.println("  1. Enroll student in course");
            System.out.println("  2. View enrollments for a student");
            System.out.println("  3. View enrollments for a course");
            System.out.println("  4. Mark enrollment as completed");
            System.out.println("  5. Cancel enrollment");
            System.out.println("  6. View all enrollments");
            System.out.println("  0. Back to main menu");

            int choice = readInt("Select option: ");
            switch (choice) {
                case 1  -> enrollStudent();
                case 2  -> viewEnrollmentsForStudent();
                case 3  -> viewEnrollmentsForCourse();
                case 4  -> markCompleted();
                case 5  -> cancelEnrollment();
                case 6  -> viewAllEnrollments();
                case 0  -> back = true;
                default -> System.out.println("[!] Invalid option.");
            }
        }
    }

    private static void enrollStudent() {
        int studentId = readInt("Enter student ID: ");
        int courseId  = readInt("Enter course ID:  ");
        try {
            Enrollment e = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("[✓] Enrolled successfully: " + e);
        } catch (Exception e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = readInt("Enter student ID: ");
        List<Enrollment> list = enrollmentService.getEnrollmentsForStudent(studentId);
        if (list.isEmpty()) {
            System.out.println("No enrollments found for student " + studentId + ".");
        } else {
            for (Enrollment e : list) {
                System.out.printf("  Enrollment[%d] -> Course %d | %s | Status: %s%n",
                        e.getId(), e.getCourseId(), e.getEnrollmentDate(), e.getStatus());
            }
        }
    }

    private static void viewEnrollmentsForCourse() {
        int courseId = readInt("Enter course ID: ");
        List<Enrollment> list = enrollmentService.getEnrollmentsForCourse(courseId);
        if (list.isEmpty()) {
            System.out.println("No enrollments found for course " + courseId + ".");
        } else {
            for (Enrollment e : list) {
                System.out.printf("  Enrollment[%d] -> Student %d | %s | Status: %s%n",
                        e.getId(), e.getStudentId(), e.getEnrollmentDate(), e.getStatus());
            }
        }
    }

    private static void markCompleted() {
        int enrollmentId = readInt("Enter enrollment ID: ");
        try {
            enrollmentService.markCompleted(enrollmentId);
            System.out.println("[✓] Enrollment " + enrollmentId + " marked COMPLETED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        int enrollmentId = readInt("Enter enrollment ID: ");
        try {
            enrollmentService.cancelEnrollment(enrollmentId);
            System.out.println("[✓] Enrollment " + enrollmentId + " CANCELLED.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("[!] " + e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        List<Enrollment> list = enrollmentService.listAllEnrollments();
        if (list.isEmpty()) {
            System.out.println("No enrollments in the system yet.");
        } else {
            System.out.println("\n-- All Enrollments (" + list.size() + ") --");
            for (Enrollment e : list) {
                System.out.println("  " + e);
            }
        }
    }

}