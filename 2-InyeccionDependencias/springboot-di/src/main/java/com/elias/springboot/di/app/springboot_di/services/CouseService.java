package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.elias.springboot.di.app.springboot_di.models.Course;
import com.elias.springboot.di.app.springboot_di.repositories.CourseRepository;

@Component 
public class CouseService {

    private CourseRepository repository = new CourseRepository();

    public List<Course> showAllCouses() {
        return repository.coursesAll().stream().map(c -> {
            Double priceTax = c.getPrice() * 1.25;
            Course newCourse = (Course) c.clone();
            newCourse.setPrice(priceTax);
            return newCourse;
        }).collect(Collectors.toList());
    
    }


    public Course finCourseById(Long id){
        return repository.findCourseById(id);
    }
}
