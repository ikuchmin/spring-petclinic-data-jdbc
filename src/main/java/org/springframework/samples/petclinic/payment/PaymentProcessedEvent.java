package org.springframework.samples.petclinic.payment;

public record PaymentProcessedEvent(Long orderId, Long paymentId) {
}
