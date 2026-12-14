package com.elias.springboot.di.app.springboot_di.models;

public class Employed {

    private Long id;
    private String name;
    private String lastName;
    private String email;
    private Double salary;

    public Employed(Long id, String name, String lastName, String email, Double salary) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public Double getSalary() {
        return salary;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLatName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalaty(Double salary) {
        this.salary = salary;
    }
}
