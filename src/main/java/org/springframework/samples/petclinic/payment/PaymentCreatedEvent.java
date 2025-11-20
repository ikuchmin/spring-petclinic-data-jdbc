package org.springframework.samples.petclinic.payment;

public record PaymentCreatedEvent(Long orderId, Long paymentId) {
}
