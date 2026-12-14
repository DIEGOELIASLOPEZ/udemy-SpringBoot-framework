package com.elias.springboot.di.app.springboot_di.repositories;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.context.annotation.SessionScope;

import com.elias.springboot.di.app.springboot_di.models.Product;


// @RequestScope Inmutabilidad ProductSerivce
// @RequestScope 

// @SessionScope Se incrementa en la sesion, si hay nueva sesion/navegador se reinicia
// Mnantener una cuenta activa o carrito activo
// @SessionScope 
@Repository("productR")
public class ProductRepository implements IProductRepository {

    private List<Product> data;

    public ProductRepository() {
        this.data = Arrays.asList(
                new Product(1l, "Corsair Memoria RAM 32GB", 6000L),
                new Product(2l, "AirPods Pro 4gen", 4500L),
                new Product(3l, "Laptop Aus 324fG", 23000L),
                new Product(4l, "Memoria USB", 250L));
    }

    public List<Product> findAll() {
        return data;
    }

    public Product findById(Long id) {
        return data.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);

    }


    

}
