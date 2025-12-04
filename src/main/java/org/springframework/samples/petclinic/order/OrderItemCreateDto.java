package org.springframework.samples.petclinic.order;

/**
 * DTO for {@link OrderItem}
 */
public record OrderItemCreateDto(Long product, Integer quantity) {
}
