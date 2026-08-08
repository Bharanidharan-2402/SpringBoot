package com.example.FirstApi.Controller;

import com.example.FirstApi.Models.Student;
import com.example.FirstApi.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService service;
   @GetMapping("/students")
    public List<Student> getStudent()
   {
       return service.getStudents();
   }
   @GetMapping("/students/{roll}")
    public Student getStudentByRollNo(@PathVariable int roll)
   {
       return service.getStudentsByRollNo(roll);
   }
   @DeleteMapping("students/{roll}")
   public String deleteStudentByRollNo(@PathVariable int roll)
   {
       boolean flag = service.deleteStudentsByRollNo(roll);
       if(flag)
           return "Deleted Successfully";
       else
           return "Student Not Found";
   }
   @PostMapping("students")
    public String addStudents(@RequestBody Student student)
   {
       boolean flag  = service.addStudents(student);
       if(flag)
           return "Student Aded Successfuly...";
       else
           return "Can't Add Stundent...";
   }
    @PutMapping("students")
    public String updateStudents(@RequestBody Student student) {
        return service.updateStudents(student);
    }
}
