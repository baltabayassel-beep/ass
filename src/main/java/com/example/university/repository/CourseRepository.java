package com.example.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.university.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}