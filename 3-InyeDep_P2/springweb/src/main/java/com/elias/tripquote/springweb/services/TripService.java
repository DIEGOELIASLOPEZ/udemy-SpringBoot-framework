package com.elias.tripquote.springweb.services;

import org.springframework.stereotype.Service;

import com.elias.tripquote.springweb.models.Activities;
import com.elias.tripquote.springweb.models.Agency;

@Service
public class TripService implements ITripService {

    private Agency agency;

    public TripService(Agency agency) {
        this.agency = agency;
    }

    @Override
    public Agency calculateQuote() {

        double subtotal = 0;
        for (Activities activity : agency.getActivities()) {
            subtotal += activity.getSubTotal();
        }

        double discount = 0d;
        if ("VIP".equalsIgnoreCase(agency.getTraveler().getMembership())) {
            discount = subtotal * 0.10;
        }

        double total = subtotal - discount;
        agency.setSubtotal(subtotal);
        agency.setDiscount(discount);
        agency.setFinalTotal(total);

        return agency;

    }

}
