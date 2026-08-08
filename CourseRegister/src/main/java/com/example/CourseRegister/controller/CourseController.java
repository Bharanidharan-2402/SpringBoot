package com.example.CourseRegister.controller;

import com.example.CourseRegister.model.Course;
import com.example.CourseRegister.model.CourseRegistry;
import com.example.CourseRegister.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5500")
public class CourseController {
    @Autowired
    CourseService service;
    @GetMapping("courses")
    public List<Course> getCourses()
    {
     return service.getCourses();
    }
    @GetMapping("courses/enrolled")
    public List<CourseRegistry> getEnrolledCourses()
    {
        return service.getEnrolledCourses();
    }
    @PostMapping("courses/register")
    public String registerCourse(@RequestParam("name") String name,@RequestParam("emailId") String emailId,
                                 @RequestParam("courseName") String courseName)
    {
      service.registerCourse(name,emailId,courseName);
      return "Congratulations..." + name + ". Enrollment Successfully for Course " + courseName;
    }
}
