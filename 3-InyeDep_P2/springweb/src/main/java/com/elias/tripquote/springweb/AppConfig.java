package com.elias.tripquote.springweb;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.elias.tripquote.springweb.models.Activities;

@Configuration
@PropertySource(value = "classpath:trip.properties", encoding = "UTF-8")
public class AppConfig {

    @Bean("beachPack")
    List<Activities> trip1() {

        Activities a1 = new Activities("Tour en Lancha", 1200.0, 2);
        Activities a2 = new Activities("Cena en la Playa", 850.0, 1);

        List<Activities> activities = Arrays.asList(a1, a2);
        return activities;
    }

    @Bean("mountainPack")
    List<Activities> mountainPack() {

        Activities a1 = new Activities("Senderismo Guiado", 900d, 2);
        Activities a2 = new Activities("Renta de Cabaña", 1500d, 3);

        return Arrays.asList(a1, a2);
    }
}
