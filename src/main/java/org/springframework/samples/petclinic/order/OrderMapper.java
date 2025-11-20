package org.springframework.samples.petclinic.order;

import org.mapstruct.*;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.payment.Payment;
import org.springframework.samples.petclinic.product.Product;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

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

    Order toEntity(OrderCreateRequestDto orderCreateRequestDto);

    OrderCreateRequestDto toOrderCreateRequestDto(Order order);

    @Mapping(target = "orderPayments", expression = "java(orderPaymentRefsToOrderPaymentRefIds(order.getOrderPaymentRefs()))")
    OrderDto toOrderDto(Order order);

    default Set<Long> orderPaymentRefsToOrderPaymentRefIds(Set<OrderPaymentRef> orderPaymentRefs) {
        return orderPaymentRefs.stream().map(r -> r.getPayment().getId()).collect(Collectors.toSet());
    }

    OrderItem toEntity(OrderCreateRequestDto.OrderItemDto orderItemDto);
}
