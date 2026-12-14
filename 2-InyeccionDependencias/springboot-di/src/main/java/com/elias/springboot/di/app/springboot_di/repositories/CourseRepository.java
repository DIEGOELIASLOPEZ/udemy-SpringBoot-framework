package com.elias.springboot.di.app.springboot_di.repositories;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.elias.springboot.di.app.springboot_di.models.Course;

@Component 
public class CourseRepository {

    public List<Course> courses;

    public CourseRepository() {
        this.courses = Arrays.asList(
                new Course(1L, "Mathematics", "Gerando", 200.0),
                new Course(2L, "chemistry", "Mike", 200.0),
                new Course(3L, "Leanguajes", "Omar", 200.0),
                new Course(4L, "Physic", "Hiram", 200.0));
    }

    public List<Course> coursesAll() {
        return courses;
    }

    public Course findCourseById(Long id) {
        return courses.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst().orElse(null);

    }
}