package org.springframework.samples.petclinic.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for {@link Payment}
 */
public record PaymentDto(Long id, String method, LocalDateTime paidAt, BigDecimal amount, String message,
                         PaymentStatus paymentStatus, Long orderId) {
}
