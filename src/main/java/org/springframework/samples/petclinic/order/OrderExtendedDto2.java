package org.springframework.samples.petclinic.order;

import org.springframework.samples.petclinic.payment.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderExtendedDto2(Long id, String number, Integer owner, Integer ownerPetId, Long ownerVisitId,
                                Set<OrderItemDto> orderItems, Set<PaymentDto> payments,
                                OrderStatus orderStatus, Instant createdDate, Instant lastModifiedDate) {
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
     * DTO for {@link org.springframework.samples.petclinic.payment.Payment}
     */
    public record PaymentDto(Long id, String method, LocalDateTime paidAt, BigDecimal amount, String message,
                             PaymentStatus paymentStatus, Long orderId) {
    }
}
