package com.example.JPADemo.repository;

import com.example.JPADemo.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
   List<Student> findByDepartment(String department);
   @Query(nativeQuery = true,value = "SELECT * FROM student WHERE age=:age AND department=:department")
   List<Student> findByAgeAndDepartment(@Param("age") int age,@Param("department") String department);
}
