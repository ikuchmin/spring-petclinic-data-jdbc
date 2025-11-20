package org.springframework.samples.petclinic.order;

import org.springframework.context.event.EventListener;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.event.AfterDeleteEvent;
import org.springframework.samples.petclinic.payment.*;
import org.springframework.samples.petclinic.product.Product;
import org.springframework.samples.petclinic.product.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
public class OrderService {


    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, PaymentRepository paymentRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
        this.productRepository = productRepository;
    }

    @EventListener
    public void handlePaymentCreatedEvent(PaymentCreatedEvent event) {
        Order order = orderRepository.findById(event.orderId()).orElseThrow();

        OrderPaymentRef orderPaymentRef = new OrderPaymentRef();
        orderPaymentRef.setPayment(AggregateReference.to(event.paymentId()));
        order.getOrderPaymentRefs().add(orderPaymentRef);

        orderRepository.save(order);
    }

    @EventListener
    public void handlePaymentProcessedEvent(PaymentProcessedEvent event) {
        Order order = orderRepository.findById(event.orderId()).orElseThrow();

//        BigDecimal orderCost = order.getOrderItems().stream().map(OrderItem::getPrice)
//            .reduce(BigDecimal::add).orElseThrow();

        List<Long> productIds = order.getOrderItems().stream().map(oi -> oi.getProduct().getId()).toList();
        List<Product> products = productRepository.findAllById(productIds);
        BigDecimal orderCost = products.stream().map(Product::getPrice).reduce(BigDecimal::add).orElseThrow();

        List<Long> paymentIds = order.getOrderPaymentRefs().stream().map(refs -> refs.getPayment().getId()).toList();
        List<Payment> processedPayments = paymentRepository.findAllById(paymentIds).stream()
            .filter(p -> p.getPaymentStatus().equals(PaymentStatus.PROCESSED)).toList();

        BigDecimal paymentsCost = processedPayments.stream().map(Payment::getAmount).reduce(BigDecimal::add).orElseThrow();

        switch (orderCost.compareTo(paymentsCost)) {
            case 0:
            case -1: {
                order.setOrderStatus(OrderStatus.PAID);
                break;
            }
            case 1: {
                order.setOrderStatus(OrderStatus.PARTIAL_PAID);
                break;
            }
        }

        orderRepository.save(order);
    }

}
