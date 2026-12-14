package com.elias.springboot.di.app.springboot_di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.Resource;

import com.elias.springboot.di.app.springboot_di.repositories.CursoRepositoryJson;
import com.elias.springboot.di.app.springboot_di.repositories.iCursoRepository;

@Configuration
@PropertySource("classpath:course.properties")
public class CourseConfig {

    @Value("classpath:json/courses.json")
    private Resource resource;

    @Bean("courseJson")
    @Primary
    iCursoRepository cursoRepositoryJson() {
        return new CursoRepositoryJson(resource);
    }

}