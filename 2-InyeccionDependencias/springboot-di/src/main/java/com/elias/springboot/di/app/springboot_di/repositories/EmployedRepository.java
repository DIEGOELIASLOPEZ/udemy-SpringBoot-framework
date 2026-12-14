package com.elias.springboot.di.app.springboot_di.repositories;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.elias.springboot.di.app.springboot_di.models.Employed;

@Component 
public class EmployedRepository {

    private List<Employed> employeds;

    public EmployedRepository() {
        this.employeds = Arrays.asList(
                new Employed(1L, "Elias", "López", "die_elias2012@hotmail.com", 18000D),
                new Employed(2L, "Diego", "Martinez", "diego@hotmail.com", 21000D),
                new Employed(3L, "Frida", "Carcamo", "frida@hotmail.com", 19000D));
    }

    public List<Employed> employedsFinAll() {
        return employeds;
    }

    public Employed employedFindById(Long id) {
        return employeds.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst().orElse(null);
    }

}
