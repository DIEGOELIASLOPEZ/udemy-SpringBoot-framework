package com.elias.restaurant.spingboot.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.restaurant.spingboot.models.Order;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private Order order;

    public OrderController(Order order) {
        this.order = order;
    }

    @GetMapping("")
    public Order showOrders() {
        return order;
    }

}
