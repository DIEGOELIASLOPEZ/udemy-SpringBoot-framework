package com.elias.springboot.di.app.springboot_di.repositories;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.elias.springboot.di.app.springboot_di.models.Flight;

@Component 
public class FlightRepository {

    private List<Flight> flights = Arrays.asList(
            new Flight(1L, "AeroMexico", "Monterrey", 3000D),
            new Flight(2L, "VivaAerobus", "Cancun", 7000.32),
            new Flight(3L, "Volaris", "Tokio", 9500d));

    public List<Flight> findAll() {
        return flights;
    }

    public Flight FlightfinById(Long id) {
        return flights.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst().orElse(null);

    }

    

}
