package org.springframework.samples.petclinic.order;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.jdbc.core.mapping.AggregateReference;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {
    Order toEntity(OrderCreateRequest orderCreateRequest);

    OrderDto toOrderDto(Order order);

    default <T, R> R mapFromAggregateReference(AggregateReference<T, R> aggregateReference) {
        if (aggregateReference == null) {
            return null;
        }
        return aggregateReference.getId();
    }

    default <T, R> AggregateReference<T, R> mapToAggregateReference(R id) {
        if (id == null) {
            return null;
        }
        return AggregateReference.to(id);
    }
}
