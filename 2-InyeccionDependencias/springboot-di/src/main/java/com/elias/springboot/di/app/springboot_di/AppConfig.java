package com.elias.springboot.di.app.springboot_di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.Resource;

import com.elias.springboot.di.app.springboot_di.repositories.IProductRepository;
import com.elias.springboot.di.app.springboot_di.repositories.ProductRepositoryJson;

@Configuration
@PropertySource("classpath:tax.properties")
public class AppConfig {

    // Metodo 2: Inyeccion del recurso mediante @Value
    @Value("classpath:json/product.json")
    private Resource resource;

    @Bean("productJson")
    @Primary
    IProductRepository productRepositoryJson() {
        // Metodo 1: Instanciacion con constructor vacio (ClassPathResource interno)
        // return new ProductRepositoryJson();

        // Metodo 2: Pasando el Resource inyectado con @Value
        return new ProductRepositoryJson(resource);
    }

}