package org.springframework.samples.petclinic.order;

import java.time.Instant;
import java.util.List;

/**
 * DTO for {@link Order}
 */
public record OrderDto(Long id, String number, Integer owner, Integer owner_pet_id, Integer owner_visit_id,
                       List<OrderItemDto> orderItems, Instant createdDate, Instant lastModifiedDate) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, Long product, Integer count) {
    }
}
