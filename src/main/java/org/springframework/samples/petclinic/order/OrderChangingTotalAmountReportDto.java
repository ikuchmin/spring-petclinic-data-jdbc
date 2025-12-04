package org.springframework.samples.petclinic.order;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link Order}
 */
public record OrderChangingTotalAmountReportDto(Long id, String number, Integer ownerPetId, Long ownerVisitId,
                                                OrderStatus orderStatus, BigDecimal totalAmount, Instant createdDate,
                                                Instant lastModifiedDate, BigDecimal totalAmountActual) {
}
