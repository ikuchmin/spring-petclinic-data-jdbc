package org.springframework.samples.petclinic.order;

import java.util.List;

/**
 * DTO for {@link Order}
 */
public record OrderCreateRequest(String number, Integer owner, Integer ownerPetId, Long ownerVisitId,
                                 List<OrderItemDto> orderItems) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long product, Integer quantity) {
    }
}
