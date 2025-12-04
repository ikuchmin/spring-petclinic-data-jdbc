package org.springframework.samples.petclinic.order;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderExtendedDto(Long id, String number, OwnerDto owner, Integer ownerPetId, Long ownerVisitId,
                               List<OrderItemDto> orderItems, Set<OrderPaymentRefDto> orderPaymentRefs,
                               OrderStatus orderStatus, BigDecimal totalAmount, Instant createdDate,
                               Instant lastModifiedDate) {
    /**
     * DTO for {@link org.springframework.samples.petclinic.owner.Owner}
     */
    public record OwnerDto(Integer id, @NotEmpty String firstName, @NotEmpty String lastName, @NotEmpty String address,
                           @NotEmpty String city, @Digits(integer = 10, fraction = 0) @NotEmpty String telephone) {
    }

    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, Long product, Integer quantity) {
    }

    /**
     * DTO for {@link OrderPaymentRef}
     */
    public record OrderPaymentRefDto(Long id, Long payment) {
    }
}
