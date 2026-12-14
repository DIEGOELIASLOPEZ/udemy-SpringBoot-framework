package com.elias.springboot.di.app.springboot_di.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.springboot.di.app.springboot_di.models.Flight;
import com.elias.springboot.di.app.springboot_di.services.FlightService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class FlightController {

    FlightService service = new FlightService();


    @GetMapping("/flights")
    public List<Flight> getFlights() {
        return service.findAllWithTaxes();
    }

    @GetMapping("flights/{id}")
    public Flight getFlightsById(@PathVariable Long id) {
        return service.findById(id);
    }
    
}
