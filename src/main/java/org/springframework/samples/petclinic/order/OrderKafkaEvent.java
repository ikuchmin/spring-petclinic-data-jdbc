package org.springframework.samples.petclinic.order;

/**
 * DTO for {@link Order}
 */
public record OrderKafkaEvent(Long id, String number, Integer owner, Integer ownerPetId, Long ownerVisitId,
                              OrderStatus orderStatus) {
}
