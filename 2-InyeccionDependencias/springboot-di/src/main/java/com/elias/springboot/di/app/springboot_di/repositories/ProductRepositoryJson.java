package com.elias.springboot.di.app.springboot_di.repositories;

import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.elias.springboot.di.app.springboot_di.models.Product;

import tools.jackson.databind.ObjectMapper;

public class ProductRepositoryJson implements IProductRepository {

    private List<Product> products;

    // Metodo 1: Constructor vacio usando ClassPathResource y getFile()
    /*
    public ProductRepositoryJson() {
        Resource resource = new ClassPathResource("json/product.json");
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            products = Arrays.asList(objectMapper.readValue(resource.getFile(), Product[].class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    */

    // Metodo 2: Constructor recibiendo Resource desde AppConfig y usando getInputStream()
    public ProductRepositoryJson(Resource resource) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            products = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Product[].class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Product> findAll() {
        return products;
    }

    @Override
    public Product findById(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

}