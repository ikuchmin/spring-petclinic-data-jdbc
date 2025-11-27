package org.springframework.samples.petclinic.order;

/**
 * DTO for {@link OrderItem}
 */
public record OrderItemCreateRequest(Long product, Integer quantity) {
}
