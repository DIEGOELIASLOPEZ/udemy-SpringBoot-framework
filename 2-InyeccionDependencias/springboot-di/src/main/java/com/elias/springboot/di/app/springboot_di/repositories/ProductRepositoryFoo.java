package com.elias.springboot.di.app.springboot_di.repositories;

import java.util.Collections;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.elias.springboot.di.app.springboot_di.models.Product;


@Repository("productFoo")
public class ProductRepositoryFoo implements IProductRepository {

    @Override
    public List<Product> findAll() {
        return Collections.singletonList(new Product(1l, "Monitor AOC 27", 2009L));
    }

    @Override
    public Product findById(Long id) {
        return new Product(1l, "Monitor AOC 27", 2009L);
    }

}
