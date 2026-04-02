package com.example.CourseRegistration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CourseRegistration.model.RegisterCourse;

public interface RegisterRepo extends JpaRepository<RegisterCourse, Integer> {

}
