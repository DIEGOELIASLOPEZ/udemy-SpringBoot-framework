package com.elias.springboot.di.app.springboot_di.repositories;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.elias.springboot.di.app.springboot_di.models.Membership;

@Repository("membershipVip")
public class MembershipRepositoryS implements IMembershipReposotory {

    @Override
    public List<Membership> findAll() {
        return Collections.singletonList(new Membership(1l, "VIP", 500D));
    }

    @Override
    public Membership findAllById(Long id) {
        return new Membership(1l, "VIP", 500D);
    }

}
