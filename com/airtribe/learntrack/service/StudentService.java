package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import com.airtribe.learntrack.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) throws InvalidInputException{
        validateStudentInput(firstName,lastName,email,batch);
        Student student=new Student(IdGenerator.getNextStudentId(),firstName,lastName,email,batch);
        studentRepository.add(student);
        return  student;
    }
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException{

        if (!InputValidator.isNonBlank(firstName)) throw new InvalidInputException("First name cannot be blank.");
        if (!InputValidator.isNonBlank(lastName))  throw new InvalidInputException("Last name cannot be blank.");
        if (!InputValidator.isNonBlank(batch))     throw new InvalidInputException("Batch cannot be blank.");


        Student student=new Student(IdGenerator.getNextStudentId(),firstName,lastName,batch);
        studentRepository.add(student);
        return student;
    }

    public void deactivateStudent(int id) throws EntityNotFoundException{
        Student student=studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        student.setActive(false);
        studentRepository.update(student);
    }

    public void activateStudent(int id) throws EntityNotFoundException{
        Student student=studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        student.setActive(true);
        studentRepository.update(student);
    }

    public void updateStudent(int id,String firstName, String lastName, String email, String batch)
            throws InvalidInputException,EntityNotFoundException{

        Student student=studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        validateStudentInput(firstName,lastName,email,batch);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }

    public List<Student> listStudents() {
        return studentRepository.getAll();
    }
    public Student findStudentById(int id) throws EntityNotFoundException{
        Student student = studentRepository.findById(id);  // ← FETCH from repository
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }
    private void validateStudentInput(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        if (!InputValidator.isNonBlank(firstName)) throw new InvalidInputException("First name cannot be blank.");
        if (!InputValidator.isNonBlank(lastName))  throw new InvalidInputException("Last name cannot be blank.");
        if (!InputValidator.isValidEmail(email))   throw new InvalidInputException("Invalid email address: " + email);
        if (!InputValidator.isNonBlank(batch))     throw new InvalidInputException("Batch cannot be blank.");
    }



}
