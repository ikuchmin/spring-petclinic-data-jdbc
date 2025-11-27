package org.springframework.samples.petclinic.order;

import java.time.Instant;
import java.util.List;

/**
 * DTO for {@link Order}
 */
public record OrderDto(Long id, String number, Integer owner, Integer ownerPetId, Long ownerVisitId,
                       List<OrderItemDto> orderItems, Instant createdDate, Instant lastModifiedDate) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, Integer quantity, Long product) {
    }
}
