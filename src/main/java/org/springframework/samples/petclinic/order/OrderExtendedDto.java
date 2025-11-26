package org.springframework.samples.petclinic.order;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.samples.petclinic.payment.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderExtendedDto(Long id, String number, OwnerDto owner, Integer ownerPetId, Long ownerVisitId,
                               Set<OrderItemDto> orderItems, Set<OrderPaymentRefDto> orderPaymentRefs,
                               OrderStatus orderStatus, Instant createdDate, Instant lastModifiedDate) {
    /**
     * DTO for {@link org.springframework.samples.petclinic.owner.Owner}
     */
    public record OwnerDto(Integer id, @NotEmpty String firstName, @NotEmpty String lastName, @NotEmpty String address,
                           @NotEmpty String city, @Digits(integer = 10, fraction = 0) @NotEmpty String telephone) {
    }

    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, ProductDto product, Integer quantity) {
        /**
         * DTO for {@link org.springframework.samples.petclinic.product.Product}
         */
        public record ProductDto(Long id, String name, BigDecimal price) {
        }
    }

    /**
     * DTO for {@link OrderPaymentRef}
     */
    public record OrderPaymentRefDto(Long id, PaymentDto payment) {
        /**
         * DTO for {@link org.springframework.samples.petclinic.payment.Payment}
         */
        public record PaymentDto(Long id, String method, LocalDateTime paidAt, BigDecimal amount, String message,
                                 PaymentStatus paymentStatus) {
        }
    }
}
