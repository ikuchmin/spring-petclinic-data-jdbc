package org.springframework.samples.petclinic.order;

import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.payment.Payment;
import org.springframework.samples.petclinic.product.Product;

import java.util.Collection;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {
    OrderMinimalDto toOrderMinimalDto(Order order);

    default <T, R> AggregateReference<T, R> mapToAggregateReference(R id) {
        if (id == null) {
            return null;
        }
        return AggregateReference.to(id);
    }

    default <T, R> R mapFromAggregateReference(AggregateReference<T, R> aggregateReference) {
        if (aggregateReference == null) {
            return null;
        }
        return aggregateReference.getId();
    }
}
