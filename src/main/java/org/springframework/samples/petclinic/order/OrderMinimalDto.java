package org.springframework.samples.petclinic.order;

import java.time.Instant;

/**
 * DTO for {@link Order}
 */
public record OrderMinimalDto(Long id, Integer pet_id, Instant createdDate, Instant lastModifiedDate) {
}
