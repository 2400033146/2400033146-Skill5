package com.inventory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class student {

    private int id = 1;
    private String name = "Harshith";
    private String gender = "Male";

    @Autowired
    private certification certification;

    public void display() {

        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);

        System.out.println("Certification: " + certification.getName());
    }
}