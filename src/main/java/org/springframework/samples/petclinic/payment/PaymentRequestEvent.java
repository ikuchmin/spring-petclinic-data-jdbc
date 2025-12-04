package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEvent;

public class PaymentRequestEvent extends ApplicationEvent {

    private final Payment payment;

    public PaymentRequestEvent(Payment payment) {
        super(payment);
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }
}
