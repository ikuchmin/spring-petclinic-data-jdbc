package org.springframework.samples.petclinic.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for {@link Payment}
 */
public record PaymentCreateRequestDto(Long orderId, String method, BigDecimal amount, String message) {
}
