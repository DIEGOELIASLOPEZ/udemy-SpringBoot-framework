package com.elias.tripquote.springweb.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Traveler {

    @Value("${traveler.name}")
    private String name;

    @Value("${traveler.membership}")
    private String membership;


    public String getName() {
        return name;
    }

    public String getMembership() {
        return membership;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMembership(String membership) {
        this.membership = membership;
    }

}
