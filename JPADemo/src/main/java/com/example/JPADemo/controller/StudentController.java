package com.example.JPADemo.controller;

import com.example.JPADemo.models.Student;
import com.example.JPADemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class StudentController {
    @Autowired
     StudentService service;
    @GetMapping("/students")
    public List<Student> getStudents()
    {
        return service.getStudents();
    }
    @GetMapping("students/{roll}")
    public ResponseEntity<Student> getStudent(@PathVariable int roll)
    {
        Student student =  service.getStudent(roll);
        if(student == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(student, HttpStatus.OK);
    }
//    @PostMapping("/students")
//    public ResponseEntity<String> addStudent(@RequestBody Student student)
//    {
//         service.addStudent(student);
//         return new ResponseEntity<>("Created",HttpStatus.CREATED);
//    }
    @PostMapping("add/student")
    public ResponseEntity<String> addStudent(@RequestParam("roll") int roll,@RequestParam("name") String name,@RequestParam("age") int age,@RequestParam("department") String department)
    {
        service.addStudent(new Student(roll,name,age,department));
        return new ResponseEntity<>("Registered...",HttpStatus.CREATED);
    }
    @DeleteMapping("students/{roll}")
    public String deleteStudent(@PathVariable int roll)
    {
        return service.deleteStudent(roll);
    }
    @PutMapping("students")
    public ResponseEntity<String> updateStudent(@RequestBody Student student)
    {
        service.updateStudent(student);
        return new ResponseEntity<>("Updated",HttpStatus.CREATED);
    }
    @GetMapping("students/department/{department}")
    public List<Student> getStudentsByTech(@PathVariable String department)
    {
        return service.getStudentsByDept(department);
    }
    @DeleteMapping("students")
    public String deleteAllStudents()
    {
        return service.deleteAllStudents();
    }
    @PostMapping("students/filter")
    public List<Student> getStudentsByAgeAndDepartment(@Param("age") int age,@Param("department") String department)
    {
        return service.getStudentsByAgeAndDepartment(age,department);
    }
}
