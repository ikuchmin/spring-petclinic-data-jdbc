package org.springframework.samples.petclinic.order;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderExtendedDto(Long id, String number, OwnerDto owner, PetDto pet, VisitDto visit, List<OrderItemDto> orderItems,
                               Set<PaymentDto> payments, BigDecimal totalCost, Instant createdDate, Instant lastModifiedDate,
                               OrderStatus orderStatuses) {
    /**
     * DTO for {@link org.springframework.samples.petclinic.owner.Owner}
     */
    public record OwnerDto(Integer id, @NotEmpty String firstName, @NotEmpty String lastName, @NotEmpty String address,
                           @NotEmpty String city, @Digits(integer = 10, fraction = 0) @NotEmpty String telephone) {
    }

    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, ProductDto product, Integer count) {
        /**
         * DTO for {@link org.springframework.samples.petclinic.product.Product}
         */
        public record ProductDto(Long id, String name, BigDecimal price) {
        }
    }

    public record PetDto(Integer id, String name, LocalDate birthDate) {
    }

    public record VisitDto(Long id, LocalDate date, String description) {
    }

    public record PaymentDto(Long id, String method, LocalDateTime paidAt, BigDecimal amount, String message) {}
}
