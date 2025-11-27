package org.springframework.samples.petclinic.order;

/**
 * DTO for {@link OrderItem}
 */
public record OrderItemCreateRequest(Integer quantity, Long product) {
}
