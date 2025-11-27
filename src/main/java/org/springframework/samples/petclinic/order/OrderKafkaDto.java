package org.springframework.samples.petclinic.order;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link Order}
 */
public record OrderKafkaDto(Long id, String number, Integer owner, Integer ownerPetId, Long ownerVisitId,
                            OrderStatus orderStatus, BigDecimal totalAmount, Instant createdDate,
                            Instant lastModifiedDate) {
}
