package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService  courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService       = studentService;
        this.courseService        = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException, Exception {

        var student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException(
                    "Student " + studentId + " is not active and cannot be enrolled.");
        }

        var course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Course " + courseId + " is not active.");
        }

        if (enrollmentRepository.existsActiveEnrollment(studentId, courseId)) {
            throw new Exception("Student " + studentId + " is already actively enrolled in course " + courseId + ".");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollmentRepository.save(enrollment);       // SAVE via repository
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        return enrollmentRepository.findByStudentId(studentId);  // FETCH from repository
    }

    /** Returns all enrollments for a given course. */
    public List<Enrollment> getEnrollmentsForCourse(int courseId) {
        return enrollmentRepository.findByCourseId(courseId);    // FETCH from repository
    }

    /** Returns all enrollments in the system. */
    public List<Enrollment> listAllEnrollments() {
        return enrollmentRepository.findAll();                   // FETCH from repository
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(id); // FETCH from repository
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", id);
        }
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsByStatus(EnrollmentStatus status) {
        return enrollmentRepository.findByStatus(status);        // FETCH from repository
    }

    public void markCompleted(int enrollmentId)
            throws EntityNotFoundException, InvalidInputException {

        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException(
                    "Only ACTIVE enrollments can be marked as completed.");
        }
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        enrollmentRepository.update(enrollment);                 // PERSIST change via repository
    }

    public void cancelEnrollment(int enrollmentId)
            throws EntityNotFoundException, InvalidInputException {

        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Only ACTIVE enrollments can be cancelled.");
        }
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        enrollmentRepository.update(enrollment);                 // PERSIST change via repository
    }
}
