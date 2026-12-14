package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.elias.springboot.di.app.springboot_di.models.Product;
import com.elias.springboot.di.app.springboot_di.repositories.IProductRepository;

@Service
public class ProductService implements IProductService {

    
    private Environment environment;
    private IProductRepository repository;

    public ProductService(IProductRepository repository, Environment environment) {
        this.repository = repository;
        this.environment = environment;
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll().stream().map(p -> {
            Double priceImp = p.getPrice() * environment.getProperty("config.price.tax", Double.class);

            // Sin usar RequestScope
            Product newProduct = (Product) p.clone();
            newProduct.setPrice(priceImp.longValue());
            return newProduct;

            // Usando RequestScope
            // p.setPrice(priceImp.longValue());
            // return p;

        }).collect(Collectors.toList());
    }

    @Override
    public Product findById(Long id) {
        return repository.findById(id);
    }

}
