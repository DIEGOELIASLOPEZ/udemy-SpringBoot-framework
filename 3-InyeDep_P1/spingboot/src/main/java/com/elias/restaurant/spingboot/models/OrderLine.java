package com.elias.restaurant.spingboot.models;

public class OrderLine {

    private Dish dish;
    private Integer quantity;

    public OrderLine() {

    }

    public OrderLine(Dish dish, Integer quantity) {
        this.dish = dish;
        this.quantity = quantity;
    }

    public Dish getDish() {
        return dish;
    }

    public void setDish(Dish dish) {
        this.dish = dish;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getTotal() {
        return dish.getPrice() * this.getQuantity();
    }

}
