package org.springframework.samples.petclinic.payment;

import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentMapper {
    Payment toEntity(PaymentProcessRequest paymentProcessRequest);

    PaymentDto toPaymentDto(Payment payment);

    Payment toEntity(PaymentPaidRequest paymentPaidRequest);

    PaymentPaidRequest toPaymentPaidRequest(Payment payment);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Payment partialUpdate(PaymentPaidRequest paymentPaidRequest, @MappingTarget Payment payment);
}
