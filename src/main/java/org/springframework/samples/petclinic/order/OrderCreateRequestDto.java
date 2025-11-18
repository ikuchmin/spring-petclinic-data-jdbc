package org.springframework.samples.petclinic.order;

import java.util.List;

/**
 * DTO for {@link Order}
 */
public record OrderCreateRequestDto(Long id, Integer owner, Integer pet_id, List<OrderItemDto> orderItems) {
    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Integer count, Long product) {
    }
}
