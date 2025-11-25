package org.springframework.samples.petclinic.order;

import org.springframework.data.relational.core.query.Criteria;

import java.time.Instant;

public record OrderFilter(String numberContains, Instant createdDateGtOrEq) {
    public Criteria toCriteria() {
        return numberContainsCriteria()
            .and(createdDateBt());
    }

    public Criteria numberContainsCriteria() {
        if (numberContains == null) return Criteria.empty();
        return Criteria.where("number").like(numberContains);
    }

    public Criteria createdDateBt() {
        if (createdDateGtOrEq == null) return Criteria.empty();
        return Criteria.where("createdDate").greaterThanOrEquals(createdDateGtOrEq);
    }
}
