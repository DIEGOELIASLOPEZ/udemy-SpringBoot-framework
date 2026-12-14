package com.elias.springboot.di.factura.springboot_difactura;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.elias.springboot.di.factura.springboot_difactura.models.Item;
import com.elias.springboot.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource( value ="classpath:data.properties", encoding = "UTF-8")
public class AppConfig {

    @Bean
    List<Item> itemsInvoice() {
        Product p1 = new Product("Lentes de Sol", 10000d);
        Product p2 = new Product("Sudaderas personzlizadas", 500d);

        return Arrays.asList(new Item(p1, 20), new Item(p2, 40));
        
    }

    @Bean("default")
    List<Item> itemsInvoiceOffice() {
        Product p1 = new Product("Impresora Brother", 20000d);
        Product p2 = new Product("Silla", 2500d);
        Product p3 = new Product("Tazas de Cafe", 150.23d);
        Product p4 = new Product("Cafetera", 3500.2d);

        return Arrays.asList(
            new Item(p1, 1), 
            new Item(p2, 100),
            new Item(p3, 400), 
            new Item(p4, 2)
        );
        
    }

}
