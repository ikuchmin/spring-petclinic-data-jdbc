package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/rest/payment")
public class PaymentRestController {

    private final PaymentRepository paymentRepository;

    private final PaymentMapper paymentMapper;
    private final ApplicationEventPublisher applicationEventPublisher;

    public PaymentRestController(PaymentRepository paymentRepository,
                                 PaymentMapper paymentMapper, ApplicationEventPublisher applicationEventPublisher) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @PostMapping
    public PaymentDto create(@RequestBody PaymentCreateRequestDto dto) {
        Payment payment = paymentMapper.toEntity(dto);
        Payment resultPayment = paymentRepository.save(payment);

        applicationEventPublisher.publishEvent(new PaymentCreatedEvent(dto.orderId(), resultPayment.getId()));

        return paymentMapper.toPaymentDto(resultPayment);
    }

    @PostMapping(path = "{id}/paid")
    public PaymentDto paid(@RequestBody PaymentInfoDto paymentInfoDto,
                           @PathVariable("id") Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(paymentId)));

        Payment updatedPayment = paymentMapper.partialUpdate(paymentInfoDto, payment);
        updatedPayment.setPaymentStatus(PaymentStatus.PROCESSED);

        paymentRepository.save(updatedPayment);

        applicationEventPublisher.publishEvent(new PaymentProcessedEvent(payment.getOrderId(), payment.getId()));

        System.out.println("Payment processed: " + updatedPayment);

        return paymentMapper.toPaymentDto(payment);
    }
}

