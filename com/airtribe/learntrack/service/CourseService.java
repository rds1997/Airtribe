package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class CourseService {
    public final CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository){
        this.courseRepository=courseRepository;
    }
    public Course addCourse(String courseName, String description, int durationInWeeks) throws InvalidInputException{
        ValidateCourseInput(courseName,description,durationInWeeks);
        Course course=new Course(IdGenerator.getNextCourseId(),courseName,description,durationInWeeks);
        courseRepository.save(course);
        return course;

    }
    public List<Course> listStudents() {
        return courseRepository.getAll();
    }

    public void activateOrDeactivateCourse(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);   // FETCH from repository
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        if (course.isActive()) {
            course.setActive(false);
        } else {
            course.setActive(true);
        }
        courseRepository.update(course);             // PERSIST change via repository
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);   // FETCH from repository
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public void ValidateCourseInput(String courseName, String description, int durationInWeeks) throws InvalidInputException{
        if(!InputValidator.isNonBlank(courseName)) throw new InvalidInputException("Course name cannot be blank.");
        if(!InputValidator.isNonBlank(description)) throw new InvalidInputException("Description cannot be blank.");
        if(!InputValidator.isPositive(durationInWeeks)) throw new InvalidInputException("Duration in weeks should be positive.");
    }
}
