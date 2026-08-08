package com.example.FirstSpringBoot;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student {
    private int age;
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    public void show()
    {
        System.out.println("In Show Method...");
    }
}
