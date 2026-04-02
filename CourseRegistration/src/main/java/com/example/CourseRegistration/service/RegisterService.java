package com.example.CourseRegistration.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegistration.model.RegisterCourse;
import com.example.CourseRegistration.repository.RegisterRepo;

@Service
public class RegisterService {
    @Autowired
    RegisterRepo registerRepo;

    public List<RegisterCourse> getEntrolledStudents() {
        return registerRepo.findAll();
    }

    public void registerStudentToCourse(String name, String email, String course_name) {
        RegisterCourse rs = new RegisterCourse();
        rs.setName(name);
        rs.setEmail(email);
        rs.setCourse_name(course_name);
        registerRepo.save(rs);
    }


}
