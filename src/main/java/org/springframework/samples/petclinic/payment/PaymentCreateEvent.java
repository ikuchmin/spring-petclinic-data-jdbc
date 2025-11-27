package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEvent;

public class PaymentCreateEvent extends ApplicationEvent {

    private final Payment payment;


    public PaymentCreateEvent(Payment payment) {
        super(payment);
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }
}
