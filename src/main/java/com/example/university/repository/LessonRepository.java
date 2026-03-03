package com.example.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.university.entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
}