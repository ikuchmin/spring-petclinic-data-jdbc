package org.springframework.samples.petclinic.payment;

import org.springframework.context.ApplicationEvent;

public class PaymentPaidEvent extends ApplicationEvent {

    private final Payment payment;


    public PaymentPaidEvent(Payment payment) {
        super(payment);
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }
}
