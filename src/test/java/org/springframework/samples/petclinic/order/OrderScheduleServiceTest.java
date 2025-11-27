package org.springframework.samples.petclinic.order;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.ActiveProfiles;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {"petclinic.orders.expiration-in-months=1"})
@ActiveProfiles("postgres")
class OrderScheduleServiceTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private JdbcClient jdbcClient;

    @Autowired
    private OrderScheduleService orderScheduleService;

    @Test
    void cancelObsoleteOrders() {
        // given
        Order newOrder = new Order();

        Order processingOrder = new Order();
        processingOrder.setOrderStatus(OrderStatus.PROCESSING);

        List<Order> orders = orderRepository.saveAll(List.of(newOrder, processingOrder));

        Instant lastModifiedDate = Instant.now()
            .atZone(ZoneOffset.UTC)
            .minusMonths(2)
            .toInstant();

        int updated = jdbcClient.sql("UPDATE order_ SET last_modified_date = ? WHERE id IN (?, ?)")
            .param(1, Timestamp.from(lastModifiedDate))
            .param(2, orders.get(0).getId())
            .param(3, orders.get(1).getId())
            .update();

        assertEquals(2, updated);

        // when
        orderScheduleService.cancelObsoleteOrders();

        // then
        List<Order> canceledOrders = orderRepository.findAllById(orders.stream().map(Order::getId).toList());
        assertEquals(OrderStatus.CANCELLED, canceledOrders.get(0).getOrderStatus());
        assertEquals(OrderStatus.CANCELLED, canceledOrders.get(1).getOrderStatus());
    }
}
