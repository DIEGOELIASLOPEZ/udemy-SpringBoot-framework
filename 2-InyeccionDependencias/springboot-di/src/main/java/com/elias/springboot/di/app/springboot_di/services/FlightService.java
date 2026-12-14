package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.elias.springboot.di.app.springboot_di.models.Flight;
import com.elias.springboot.di.app.springboot_di.repositories.FlightRepository;

@Component 
public class FlightService {

    FlightRepository repository = new FlightRepository();

    public List<Flight> findAllWithTaxes() {
        return repository.findAll().stream().map(f -> {
            Double priceTax = f.getBasePrice() * 1.16;
            Flight newFlight = (Flight) f.clone();
            newFlight.setBasePrice(priceTax);
            return newFlight;
        }).collect(Collectors.toList());
    }

    public Flight findById(Long id) {
        return repository.FlightfinById(id);
    }

}
