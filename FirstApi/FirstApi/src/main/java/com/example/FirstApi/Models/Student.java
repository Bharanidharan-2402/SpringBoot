package com.example.FirstApi.Models;

import lombok.Data;

@Data
public class Student {
    private int roll;
    private String name ;
    private String subject;
    public Student(int roll,String name, String subject) {
        this.name = name;
        this.roll = roll;
        this.subject = subject;
    }

    public Student() {

    }
}
