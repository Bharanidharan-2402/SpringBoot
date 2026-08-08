package com.example.CourseRegister.service;

import com.example.CourseRegister.model.Course;
import com.example.CourseRegister.model.CourseRegistry;
import com.example.CourseRegister.repository.CourseRegistryRepo;
import com.example.CourseRegister.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseService {
    @Autowired
    CourseRepo courseRepo;
    @Autowired
    CourseRegistryRepo courseRegistryRepo;
    public List<Course> getCourses() {
        return courseRepo.findAll();
    }

    public List<CourseRegistry> getEnrolledCourses() {
        return courseRegistryRepo.findAll();
    }

    public void registerCourse(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry = new CourseRegistry(name,emailId,courseName);
        courseRegistryRepo.save(courseRegistry);
    }
}
