package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/rest/payments")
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
    public PaymentDto create(@RequestBody PaymentCreateRequest paymentCreateRequest) {
        Payment payment = paymentMapper.toEntity(paymentCreateRequest);

        Payment resultPayment = paymentRepository.save(payment);

        applicationEventPublisher.publishEvent(new PaymentPendingEvent(resultPayment));

        return paymentMapper.toPaymentDto(resultPayment);
    }

    @PostMapping("/{paymentId}/paid")
    public PaymentDto paid(@RequestBody PaymentPaidRequest paymentPaidRequest,
                           @PathVariable("paymentId") Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(paymentId)));

        Payment updatedPayment = paymentMapper.partialUpdate(paymentPaidRequest, payment);

        payment.setPaymentStatus(PaymentStatus.PAID);

        Payment savedPayment = paymentRepository.save(updatedPayment);

        applicationEventPublisher.publishEvent(new PaymentPaidEvent(savedPayment));

        return paymentMapper.toPaymentDto(savedPayment);
    }
}

