package com.elias.springboot.di.app.springboot_di.repositories;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.elias.springboot.di.app.springboot_di.models.Membership;

@Primary
@Repository("membershipStandard")
public class MembershipRepository implements IMembershipReposotory {

    private List<Membership> memberships;

    public MembershipRepository() {
        this.memberships = Arrays.asList(
                new Membership(1L, "Basic", 100D),
                new Membership(2L, "Standard", 200D),
                new Membership(3L, "Family", 300D));
    }

    @Override
    public List<Membership> findAll() {

        return memberships;
    }

    @Override
    public Membership findAllById(Long id) {
        return memberships.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst().orElse(null);
    }

}
