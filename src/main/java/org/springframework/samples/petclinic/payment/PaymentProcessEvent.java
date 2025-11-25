package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEvent;

public class PaymentProcessEvent extends ApplicationEvent {

    private final Payment payment;

    public PaymentProcessEvent(Payment payment) {
        super(payment);
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }
}
