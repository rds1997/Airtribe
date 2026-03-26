package com.airtribe.learntrack.entity;

import java.util.UUID;

public class Student extends Person{

    private String batch;
    private boolean active;
    private static int studentIdCounter;
    public static int getNextStudentId(){
        return studentIdCounter;
    }

    public Student(int id, String firstName,String lastName,String email,String batch){
        super(id,firstName,lastName,email);
        this.batch = batch;
        this.active = true;
    }
    public Student(int id, String firstName,String lastName,String batch){
        super(id,firstName,lastName,null);
        this.batch = batch;
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
