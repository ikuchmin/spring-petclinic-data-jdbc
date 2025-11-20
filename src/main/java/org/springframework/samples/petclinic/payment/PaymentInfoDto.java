package org.springframework.samples.petclinic.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for {@link Payment}
 */
public record PaymentInfoDto(String method, LocalDateTime paidAt, BigDecimal amount, String message,
                             Long orderId) {
}
