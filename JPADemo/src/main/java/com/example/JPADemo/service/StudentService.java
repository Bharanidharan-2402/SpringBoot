package com.example.JPADemo.service;

import com.example.JPADemo.models.Student;
import com.example.JPADemo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepo studentrepo;
    public List<Student> getStudents() {
       return studentrepo.findAll();
    }

    public void addStudent(Student student) {
        studentrepo.save(student);
    }

    public String deleteStudent(int roll) {
        studentrepo.deleteById(roll);
        return "Deleted Successfully...";
    }

    public Student getStudent(int roll) {
        return studentrepo.findById(roll).orElse(null);
    }

    public String updateStudent(Student student) {
        studentrepo.save(student);
        return "Updated Successfully";
    }

    public List<Student> getStudentsByDept(String department)
    {
        return studentrepo.findByDepartment(department);
    }

    public String deleteAllStudents() {
        studentrepo.deleteAll();
        return "All Data Deleted";
    }

    public List<Student> getStudentsByAgeAndDepartment(int age,String department) {
        return studentrepo.findByAgeAndDepartment(age,department);
    }
}
