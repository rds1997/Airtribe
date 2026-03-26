package com.airtribe.learntrack.entity;

import java.util.UUID;

public class Trainer extends Person{

    public Trainer(int id, String firstName, String lastName, String email){
        super(id,firstName,lastName,email);
    }
    @Override
    public String getDisplayName(){

        return getLastName()+" "+getFirstName();
    }
}
