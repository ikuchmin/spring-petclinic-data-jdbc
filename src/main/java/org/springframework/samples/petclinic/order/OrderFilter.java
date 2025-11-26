package org.springframework.samples.petclinic.order;

import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.samples.petclinic.owner.Owner;

import java.time.Instant;

public record  OrderFilter(String numberContains, Instant createdDateGte, Integer owner, Integer ownerPetId) {
    public Criteria toCriteria() {
        return numberContainsCriteria()
            .and(createdDateGteCriteria())
            .and(ownerCriteria())
            .and(ownerPetIdCriteria());
    }

    public Criteria numberContainsCriteria() {
        if (numberContains == null) return Criteria.empty();
        return Criteria.where("number").like(numberContains);
    }

    public Criteria createdDateGteCriteria() {
        if (createdDateGte == null) return Criteria.empty();
        return Criteria.where("createdDate").greaterThanOrEquals(createdDateGte);
    }

    public Criteria ownerCriteria() {
        if (owner == null) return Criteria.empty();
        return Criteria.where("owner_id").is(AggregateReference.to(owner));
    }

    public Criteria ownerPetIdCriteria() {
        if (ownerPetId == null) return Criteria.empty();
        return Criteria.where("owner_pet_id").is(ownerPetId);
    }
}
