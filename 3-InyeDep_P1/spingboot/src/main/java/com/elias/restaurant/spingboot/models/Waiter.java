package com.elias.restaurant.spingboot.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Waiter {

    @Value("${waiter.name}")
    private String name;
    @Value("${waiter.shift}")
    private String shift;

    public Waiter() {

    }

    public String getName() {
        return name;
    }

    public String getShift() {
        return shift;
    }

    public void setName(String name){this.name = name;}

    public void setShift(String shift){this.shift = shift;}

}
