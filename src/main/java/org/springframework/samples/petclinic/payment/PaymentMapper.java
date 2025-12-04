package org.springframework.samples.petclinic.payment;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentMapper {
    Payment toEntity(PaymentCreateRequest paymentCreateRequest);

    PaymentDto toPaymentDto(Payment payment);

    Payment toEntity(PaymentPaidRequest paymentPaidRequest);

    PaymentPaidRequest toPaymentPaidRequest(Payment payment);
}
