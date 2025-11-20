package org.springframework.samples.petclinic.payment;

import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentMapper {
    Payment toEntity(PaymentDto paymentDto);

    PaymentDto toPaymentDto(Payment payment);

    Payment toEntity(PaymentCreateRequestDto paymentCreateRequestDto);

    PaymentCreateRequestDto toPaymentCreateRequestDto(Payment payment);

    Payment toEntity(PaymentInfoDto paymentInfoDto);



    PaymentInfoDto toPaymentInfoDto(Payment payment);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Payment partialUpdate(PaymentInfoDto paymentDto, @MappingTarget Payment payment);
}
