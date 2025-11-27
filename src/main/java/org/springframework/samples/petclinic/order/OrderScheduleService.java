package org.springframework.samples.petclinic.order;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

@Service
public class OrderScheduleService {

    private final OrderRepository orderRepository;
    private final OrderScheduleRepository orderScheduleRepository;

    @Value("${petclinic.orders.expiration-in-months}")
    private long petclinicOrdersExpirationInMonths;

    public OrderScheduleService(OrderRepository orderRepository, OrderScheduleRepository orderScheduleRepository) {
        this.orderRepository = orderRepository;
        this.orderScheduleRepository = orderScheduleRepository;
    }

    @Scheduled(cron = "0 0 2 * * *")
    public void cancelObsoleteOrders() {

        Instant expirationDate = Instant.now()
            .atZone(ZoneOffset.UTC)
            .minusMonths(petclinicOrdersExpirationInMonths)
            .toInstant();

        orderScheduleRepository.cancelToOldNotPaidOrders(expirationDate);
    }
}
