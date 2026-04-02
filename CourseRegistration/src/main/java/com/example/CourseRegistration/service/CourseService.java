package com.example.CourseRegistration.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegistration.model.Course;
import com.example.CourseRegistration.repository.CourseRepo;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

}
