package org.springframework.samples.petclinic.product;

import java.math.BigDecimal;

/**
 * DTO for {@link Product}
 */
public record ProductDto(Long id, String name, BigDecimal price) {
}
