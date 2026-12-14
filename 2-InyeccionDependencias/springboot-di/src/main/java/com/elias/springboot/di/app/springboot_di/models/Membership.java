package com.elias.springboot.di.app.springboot_di.models;

public class Membership {

    private Long id;
    private String planName;
    private Double monthlyPrice;

    public Membership() {
    }

    public Membership(Long id, String planName, Double monthlyPrice) {
        this.id = id;
        this.planName = planName;
        this.monthlyPrice = monthlyPrice;
    }

    public Long getId() {
        return id;
    }

    public String getPlanName() {
        return planName;
    }

    public Double getMonthlyPrice() {
        return monthlyPrice;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public void setMonthlyPrice(Double monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    @Override
    public  Object clone() {
        try {
            return super.clone();

        } catch (CloneNotSupportedException e) {
            return new Membership(this.getId(), this.getPlanName(), this.getMonthlyPrice());
        }

    }

}
