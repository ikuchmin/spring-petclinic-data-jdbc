package org.springframework.samples.petclinic.order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderDto(Long id, Integer owner, Integer pet_id,
                       List<OrderItemDto> orderItems,
                       Set<Long> orderPaymentRefPayments,
                       Instant createdDate, Instant lastModifiedDate) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, BigDecimal price,
                               Integer count, String productName,
                               BigDecimal cost,
                               Long product) {
    }
}
