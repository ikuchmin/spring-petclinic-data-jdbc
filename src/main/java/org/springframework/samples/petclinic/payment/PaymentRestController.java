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
    public PaymentDto request(@RequestBody PaymentCreateRequest createRequest) {
        Payment payment = paymentMapper.toEntity(createRequest);
        Payment resultPayment = paymentRepository.save(payment);

         applicationEventPublisher.publishEvent(new PaymentRequestEvent(resultPayment));

        return paymentMapper.toPaymentDto(resultPayment);
    }

    @PostMapping("/{paymentId}/paid")
    public PaymentDto paid(@RequestBody PaymentPaidRequest paidRequest,
                           @PathVariable("paymentId") Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(paymentId)));

        Payment updatedPayment = paymentMapper.partialUpdate(paidRequest, payment);

        updatedPayment.setPaymentStatus(PaymentStatus.PAID);

        Payment savedPayment = paymentRepository.save(updatedPayment);

        applicationEventPublisher.publishEvent(new PaymentPaidEvent(savedPayment));

        return paymentMapper.toPaymentDto(savedPayment);
    }
}

