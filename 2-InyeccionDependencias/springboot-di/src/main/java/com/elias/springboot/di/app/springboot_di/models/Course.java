package com.elias.springboot.di.app.springboot_di.models;

public class Course implements Cloneable {
    private Long id;
    private String title;
    private String instructor;
    private Double price;

    public Course() {
    }

    public Course(Long id, String title, String instructor, Double price) {
        this.id = id;
        this.title = title;
        this.instructor = instructor;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public Object clone() {
        try {
            return super.clone();

        } catch (CloneNotSupportedException e) {

            return new Course(this.getId(), this.getTitle(), this.getInstructor(), this.getPrice());
        }

    }

}
