package org.springframework.samples.petclinic.order;

import java.util.List;

/**
 * DTO for {@link Order}
 */
public record OrderCreateRequest(Integer owner, Integer owner_pet_id, Integer owner_visit_id,
                                 List<OrderItemDto> orderItems) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long product, Integer count) {
    }
}
