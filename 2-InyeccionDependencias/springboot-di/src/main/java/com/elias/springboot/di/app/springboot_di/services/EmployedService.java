package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.elias.springboot.di.app.springboot_di.models.Employed;
import com.elias.springboot.di.app.springboot_di.repositories.EmployedRepository;

@Component 
public class EmployedService {

    private EmployedRepository repository = new EmployedRepository();

    public List<Employed> findAllWithBonus() {
        return repository.employedsFinAll().stream().map(e -> {
            Double SalaryWithBonus = e.getSalary() * 1.10;

            return new Employed(e.getId(), e.getName(), e.getLastName(), e.getEmail(), SalaryWithBonus);
        }).collect(Collectors.toList());
    }

}
