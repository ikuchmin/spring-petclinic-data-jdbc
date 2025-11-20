package org.springframework.samples.petclinic.order;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.payment.Payment;
import org.springframework.samples.petclinic.product.Product;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * DTO for {@link Order}
 */
public record OrderExtendedDto(Long id, OwnerDto owner, PetDto pet, List<OrderItemDto> orderItems,
                               Set<PaymentDto> orderPayments, Instant createdDate,
                               Instant lastModifiedDate, OrderStatus orderStatus) {
    /**
     * DTO for {@link Owner}
     */
    public record OwnerDto(Integer id, @NotEmpty String firstName, @NotEmpty String lastName, @NotEmpty String address,
                           @NotEmpty String city, @Digits(integer = 10, fraction = 0) @NotEmpty String telephone) {
        /**
         * DTO for {@link Pet}
         */
    }

    public record PetDto(Integer id, String name, LocalDate birthDate, Integer type, Integer owner) {
    }

    /**
     * DTO for {@link OrderItem}
     */
    public record OrderItemDto(Long id, BigDecimal price, Integer count, String productName, BigDecimal cost,
                               ProductDto product) {
        /**
         * DTO for {@link Product}
         */
        public record ProductDto(Long id, String name, BigDecimal price) {
        }
    }

    /**
     * DTO for {@link Payment}
     */
    public record PaymentDto(Long id, String method, LocalDateTime paidAt, BigDecimal amount, String message) {
    }
}
