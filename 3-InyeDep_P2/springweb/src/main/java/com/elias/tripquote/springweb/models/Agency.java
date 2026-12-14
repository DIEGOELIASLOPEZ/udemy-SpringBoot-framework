package com.elias.tripquote.springweb.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Agency {

    @Value("${agency.name}")
    private String name;

    private List<Activities> activities;
    private Traveler traveler;
    private Double subtotal;
    private Double discount;
    private Double finalTotal;

    // public Agency(@Qualifier("beachPack") List<Activities> activities, Traveler traveler) {
    //     this.activities = activities;
    //     this.traveler = traveler;
    // }
    public Agency(@Qualifier("mountainPack") List<Activities> activities, Traveler traveler) {
        this.activities = activities;
        this.traveler = traveler;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Activities> getActivities() {
        return activities;
    }

    public void setActivities(List<Activities> activities) {
        this.activities = activities;
    }

    public Traveler getTraveler() {
        return traveler;
    }

    public void setTraveler(Traveler traveler) {
        this.traveler = traveler;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Double getFinalTotal() {
        return finalTotal;
    }

    public void setFinalTotal(Double finalTotal) {
        this.finalTotal = finalTotal;
    }

}
