package org.springframework.samples.petclinic.order;

import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderCreateRequest(Integer owner, Integer ownerPetId, Long ownerVisitId, Set<OrderItemDto> orderItems) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long product, Integer quantity) {
    }
}
