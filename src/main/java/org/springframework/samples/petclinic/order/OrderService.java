package org.springframework.samples.petclinic.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.samples.petclinic.payment.Payment;
import org.springframework.samples.petclinic.payment.PaymentPaidEvent;
import org.springframework.samples.petclinic.payment.PaymentRequestEvent;
import org.springframework.samples.petclinic.product.Product;
import org.springframework.samples.petclinic.product.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @EventListener
    public void handlePaymentRequestEvent(PaymentRequestEvent event) {
        Payment payment = event.getPayment();
        Order order = orderRepository.findById(payment.getOrderId()).orElse(null);

        if (order == null) {
            log.warn("Order not found for payment {}", payment.getId());
            return;
        }

        OrderPaymentRef orderPaymentRef = new OrderPaymentRef();
        orderPaymentRef.setPayment(AggregateReference.to(payment.getId()));

        order.getOrderPaymentRefs().add(orderPaymentRef);

        List<Long> productIds = order.getOrderItems().stream()
            .map(oi -> oi.getProduct().getId()).toList();

        Map<Long, Product> products = productRepository.findAllById(productIds).stream()
            .collect(Collectors.toMap(Product::getId, Function.identity()));

        BigDecimal totalAmount = order.getOrderItems().stream()
            .map(oi ->
                products.get(oi.getProduct().getId()).getPrice().multiply(BigDecimal.valueOf(oi.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalAmount(totalAmount);

        order.setOrderStatus(OrderStatus.PROCESSING);

        orderRepository.save(order);
    }

    @EventListener
    public void handlePaymentPaidEvent(PaymentPaidEvent event) {
        Payment payment = event.getPayment();
        Order order = orderRepository.findById(payment.getOrderId()).orElse(null);

        if (order == null) {
            log.warn("Order not found during paid event for payment {}", payment.getId());
            return;
        }

        order.setOrderStatus(OrderStatus.PAID);

        orderRepository.save(order);
    }


}
