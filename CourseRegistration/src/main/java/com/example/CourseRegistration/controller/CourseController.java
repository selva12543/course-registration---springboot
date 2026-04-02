package com.example.CourseRegistration.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.model.RegisterCourse;
import com.example.CourseRegistration.service.CourseService;
import com.example.CourseRegistration.service.RegisterService;

@RestController
@CrossOrigin(origins = "*")
public class CourseController {
   
    @Autowired
    CourseService courseService;
     // get all courses
    @GetMapping("/courses")
    public List<Course> getAllCourses(){
       return courseService.getAllCourses();
    }
    
    // get etrolled student
    @Autowired
    RegisterService rs;
    @GetMapping("/entrolled")
    public List<RegisterCourse> entrolledStudents(){
        return rs.getEntrolledStudents();
    }

    // post 
    @PostMapping("/register")
    public String registerCourse(@RequestParam ("name") String name, @RequestParam("email") String email,  @RequestParam("course_name") String course_name){
        rs.registerStudentToCourse(name, email, course_name);
        return "Student Registered Successfully";
    }




}
