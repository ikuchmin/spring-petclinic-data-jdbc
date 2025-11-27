package org.springframework.samples.petclinic.order;

import java.util.List;

/**
 * DTO for {@link Order}
 */
public record OrderCreateRequest(Integer owner, Integer ownerPetId, Long ownerVisitId, List<OrderItemDto> orderItems) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Integer quantity, Long product) {
    }
}
