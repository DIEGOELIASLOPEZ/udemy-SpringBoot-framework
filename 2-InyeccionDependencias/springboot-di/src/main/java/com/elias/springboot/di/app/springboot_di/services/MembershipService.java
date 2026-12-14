package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.PrimitiveIterator;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.elias.springboot.di.app.springboot_di.models.Membership;
import com.elias.springboot.di.app.springboot_di.repositories.IMembershipReposotory;

@Service 
public class MembershipService implements IMembershipService {

    private Environment environment;
    private IMembershipReposotory reposotory;

    public MembershipService(@Qualifier("membershipVip") IMembershipReposotory reposotory, Environment environment) {
        this.reposotory = reposotory;
        this.environment = environment;
    }

    @Override
    public List<Membership> findAll() {
        return reposotory.findAll().stream().map(m -> {
            Double taxMemberShip = m.getMonthlyPrice() * environment.getProperty("config.price.tax", Double.class);

            Membership newMembership = (Membership) m.clone();
            newMembership.setMonthlyPrice(taxMemberShip);
            return newMembership;
        }).collect(Collectors.toList());
    }

    @Override
    public Membership findById(Long id) {
        return reposotory.findAllById(id);
    }

}
