package com.example.university.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.university.repository.*;
import com.example.university.entity.*;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course addLessonToCourse(Long courseId, Lesson lesson) {

        Course course = courseRepository.findById(courseId).orElseThrow();

        lesson.setCourse(course);
        course.getLessons().add(lesson);

        return courseRepository.save(course);
    }

    public Course getCourse(Long id) {
        return courseRepository.findById(id).orElseThrow();
    }
}