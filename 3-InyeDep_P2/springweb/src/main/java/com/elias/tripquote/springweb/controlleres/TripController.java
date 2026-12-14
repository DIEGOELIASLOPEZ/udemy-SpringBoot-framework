package com.elias.tripquote.springweb.controlleres;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.tripquote.springweb.models.Agency;
import com.elias.tripquote.springweb.services.ITripService;
import com.elias.tripquote.springweb.services.TripService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/trip")
public class TripController {

    private ITripService service;

    public TripController(ITripService service) {
        this.service = service;
    }

    @GetMapping("")
    public Agency calculateQuote() {
        return service.calculateQuote();
    }

}
