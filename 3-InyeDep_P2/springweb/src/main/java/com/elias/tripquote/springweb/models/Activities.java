package com.elias.tripquote.springweb.models;

public class Activities {

    private String name;
    private Double price;
    private Integer days;

    public Activities(String name, Double price, Integer days) {

        this.name = name;
        this.price = price;
        this.days = days;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getDays() {
        return days;
    }

    public void setDays(Integer days) {
        this.days = days;
    }

    public Double getSubTotal() {
        return this.getPrice() * this.getDays();
    }

}
