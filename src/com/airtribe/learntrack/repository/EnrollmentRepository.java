package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepository {

    private final ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    public Enrollment findById(int id) {
        for (Enrollment e : enrollments) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> results = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                results.add(e);
            }
        }
        return results;
    }

    public List<Enrollment> findByCourseId(int courseId) {
        List<Enrollment> results = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getCourseId() == courseId) {
                results.add(e);
            }
        }
        return results;
    }

    public List<Enrollment> findByStatus(EnrollmentStatus status) {
        List<Enrollment> results = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStatus() == status) {
                results.add(e);
            }
        }
        return results;
    }

    public boolean existsActiveEnrollment(int studentId, int courseId) {
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId
                    && e.getCourseId() == courseId
                    && e.getStatus() == EnrollmentStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }

    /**
     * Replaces the stored enrollment entry that has the same ID as updatedEnrollment.
     * Returns true if found and updated, false if no matching ID was found.
     */
    public boolean update(Enrollment updatedEnrollment) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId() == updatedEnrollment.getId()) {
                enrollments.set(i, updatedEnrollment);
                return true;
            }
        }
        return false;
    }

    /**
     * Hard-deletes an enrollment by ID.
     * Returns true if removed, false if not found.
     */
    public boolean deleteById(int id) {
        return enrollments.removeIf(e -> e.getId() == id);
    }

    /**
     * Returns the total number of enrollments stored.
     */
    public int count() {
        return enrollments.size();
    }

}
