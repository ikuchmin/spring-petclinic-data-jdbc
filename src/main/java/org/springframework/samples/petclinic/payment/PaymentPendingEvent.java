package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEvent;

public class PaymentPendingEvent extends ApplicationEvent {

    private final Payment payment;

    public PaymentPendingEvent(Payment payment) {
        super(payment);
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }
}
