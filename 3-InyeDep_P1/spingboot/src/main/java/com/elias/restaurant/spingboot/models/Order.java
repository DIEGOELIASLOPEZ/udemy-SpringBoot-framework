package com.elias.restaurant.spingboot.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class Order {

    // Inyeccion de dependencias - Metodo 1
    // @Autowired
    // private Waiter waiter;

    // @Value("${order.table}")
    // private String table;

    // @Autowired
    // @Qualifier("dinnerMenu")
    // private List<OrderLine> orderLines;


     // Inyeccion de dependencias - Metodo 2
    private  Waiter waiter;
    private String table;
    private List<OrderLine> orderLines;

    public Order(
            Waiter waiter,
            @Value("${order.table}") String table,
            @Qualifier("dinnerMenu") List<OrderLine> orderLines) {

        this.waiter = waiter;
        this.table = table;
        this.orderLines = orderLines;

    }

    @PostConstruct
    public void init() {
        System.out.println("Abriendo pedido para " + table);
    }

    public Waiter getWaiter() {
        return waiter;
    }

    public String getTable() {
        return table;
    }

    public void setTable(String table) {
        this.table = table;
    }

    public List<OrderLine> getOrderLines() {
        return orderLines;
    }

    public void setOrderLines(List<OrderLine> orderLines) {
        this.orderLines = orderLines;
    }

    public Double getTotal() {
        Double total = 0d;
        for (OrderLine orderLine : orderLines) {
            total += orderLine.getTotal();
        }

        return total;
    }

}
