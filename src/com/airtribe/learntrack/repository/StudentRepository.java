package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    private final ArrayList<Student> students = new ArrayList<>();

    public Student findById(int id){
        for(Student s:students){
            if(s.getId()==id)
            {
                return s;
            }
        }
        return null;
    }
    public void add(Student student) {
        students.add(student);
    }
    public boolean update(Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == updatedStudent.getId()) {
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }
    public List<Student> getAll() {
        return new ArrayList<>(students);
    }
}
