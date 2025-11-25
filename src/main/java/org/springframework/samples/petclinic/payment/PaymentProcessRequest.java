package org.springframework.samples.petclinic.payment;

import java.math.BigDecimal;

/**
 * DTO for {@link Payment}
 */
public record PaymentProcessRequest(String method, BigDecimal amount, Long orderId) {
}
