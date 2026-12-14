package com.elias.springboot.di.app.springboot_di.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.springboot.di.app.springboot_di.models.Course;
import com.elias.springboot.di.app.springboot_di.models.Product;
import com.elias.springboot.di.app.springboot_di.services.CouseService;
import com.elias.springboot.di.app.springboot_di.services.IProductService;
import com.elias.springboot.di.app.springboot_di.services.ProductService;

@RestController
@RequestMapping("/api")
public class SomeController {

    @Autowired 
    private IProductService service;
    private CouseService couseService = new CouseService();

    @GetMapping("")
    public List<Product> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product show(@PathVariable Long id) {
        return service.findById(id);
    }
    @GetMapping("/c")
    public List<Course> courses() {
        return couseService.showAllCouses();
    }

    @GetMapping("/c/{id}")
    public Course showCourseId(@PathVariable Long id) {
        return couseService.finCourseById(id);
    }


    




}
