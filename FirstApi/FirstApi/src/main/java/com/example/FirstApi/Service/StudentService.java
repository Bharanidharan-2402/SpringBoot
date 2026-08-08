package com.example.FirstApi.Service;

import com.example.FirstApi.Models.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Component
public class StudentService {

    List<Student> studentList = new ArrayList<>(
            Arrays.asList(
                    new Student(1,"Bharani","Java"),
                    new Student(2,"Sam","Web Tech")
            )
    );

    public List<Student> getStudents() {
        return studentList;
    }

    public Student getStudentsByRollNo(int roll) {
        for(Student i : studentList)
        {
            if(i.getRoll() == roll)
                return i;
        }
        return new Student();
    }

    public boolean deleteStudentsByRollNo(int roll) {
        for(Student i : studentList)
        {
            if(i.getRoll() == roll) {
                studentList.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean addStudents(Student student) {
        studentList.add(student);
        return true;
    }

    public String updateStudents(Student student) {
        int index = -1;
        for(int i = 0; i < studentList.size(); i++)
        {
            if(studentList.get(i).getRoll() == student.getRoll())
            {
                index = i;
                break;
            }
        }
        if(index != -1)
        {
            studentList.set(index,student);
            return "Updated Successfully...";
        }
        else
            return "Student Not Found";
    }
}
