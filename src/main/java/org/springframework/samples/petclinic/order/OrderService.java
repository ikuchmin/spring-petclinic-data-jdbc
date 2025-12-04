package org.springframework.samples.petclinic.order;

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


    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @EventListener
    public void handlePaymentRequestEvent(PaymentRequestEvent event) {
        Payment payment = event.getPayment();

        Order order = orderRepository.findById(payment.getOrderId()).orElseThrow();

        OrderPaymentRef orderPaymentRef = new OrderPaymentRef();
        orderPaymentRef.setPayment(AggregateReference.to(payment.getId()));
        order.getOrderPaymentRefs().add(orderPaymentRef);

        List<Long> productIds = order.getOrderItems().stream()
            .map(i -> i.getProduct().getId())
            .toList();

        Map<Long, Product> products = productRepository.findAllById(productIds).stream()
            .collect(Collectors.toMap(Product::getId, Function.identity()));

        BigDecimal totalAmount = order.getOrderItems().stream()
            .map(i ->
                products.get(i.getProduct().getId()).getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalAmount(totalAmount);

        order.setOrderStatus(OrderStatus.PROCESSING);

        orderRepository.save(order);
    }

    @EventListener
    public void handlePaymentPaidEvent(PaymentPaidEvent event) {
        Order order = orderRepository.findById(event.getPayment().getOrderId()).orElseThrow();

        order.setOrderStatus(OrderStatus.PAID);

        orderRepository.save(order);
    }
}
