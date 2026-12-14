package com.elias.restaurant.spingboot;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.elias.restaurant.spingboot.models.Dish;
import com.elias.restaurant.spingboot.models.OrderLine;

@Configuration
@PropertySource(value = "classpath:restaurant.properties", encoding = "UTF-8")
public class AppConfig {

    @Bean
    List<OrderLine> breakfastMenu() {
        return Arrays.asList(
                new OrderLine(new Dish("Chilaquiles", 149.9), 12),
                new OrderLine(new Dish("Molletes", 99.5), 10),
                new OrderLine(new Dish("Huevos con Jamon", 120.3), 3));
    }

    @Bean
    List<OrderLine> dinnerMenu() {
        return Arrays.asList(
                new OrderLine(new Dish("Tacos al Pastor", 18.3), 20),
                new OrderLine(new Dish("Sopes de pollo", 30.5), 12),
                new OrderLine(new Dish("Cuernitos", 100.3), 5));
    }
}
