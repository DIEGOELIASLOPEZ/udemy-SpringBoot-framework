package com.elias.springboot.di.app.springboot_di.models;

public class Flight {

    private Long id;
    private String airline;
    private String destination;
    private Double basePrice;

    public Flight() {
    }

    public Flight(Long id, String airline, String destination, Double basePrice) {

        this.id = id;
        this.airline = airline;
        this.destination = destination;
        this.basePrice = basePrice;
    }

    public Long getId() {
        return id;
    }

    public String getAirline() {
        return airline;
    }

    public String getDestination() {
        return destination;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {

            return new Flight(this.getId(), this.getAirline(), this.getDestination(), this.getBasePrice());
        }
    }

}
