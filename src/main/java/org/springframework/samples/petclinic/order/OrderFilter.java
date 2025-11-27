package org.springframework.samples.petclinic.order;

import org.springframework.data.relational.core.query.Criteria;
import org.springframework.samples.petclinic.owner.Owner;

import java.time.Instant;

public record OrderFilter(String numberContains, Integer owner, Integer ownerPetId, Instant createdDateGte) {
    public Criteria toCriteria() {
        return numberContainsCriteria()
            .and(ownerCriteria())
            .and(ownerPetIdCriteria())
            .and(createdDateGteCriteria());
    }

    public Criteria numberContainsCriteria() {
        if (numberContains == null) return Criteria.empty();
        return Criteria.where("number").like(numberContains);
    }

    public Criteria ownerCriteria() {
        if (owner == null) return Criteria.empty();
        return Criteria.where("owner_id").is(owner);
    }

    public Criteria ownerPetIdCriteria() {
        if (ownerPetId == null) return Criteria.empty();
        return Criteria.where("owner_pet_id").is(ownerPetId);
    }

    public Criteria createdDateGteCriteria() {
        if (createdDateGte == null) return Criteria.empty();
        return Criteria.where("createdDate").greaterThanOrEquals(createdDateGte);
    }
}
