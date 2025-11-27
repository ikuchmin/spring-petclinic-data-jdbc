package org.springframework.samples.petclinic.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.data.relational.core.mapping.event.AfterSaveEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderIntegrationService {

    private static final Logger log = LoggerFactory.getLogger(OrderIntegrationService.class);
    private final OrderKafkaMapper orderKafkaMapper;

    private final KafkaTemplate<String, OrderChangingKafkaEvent> kafkaTemplate;

    public OrderIntegrationService(OrderKafkaMapper orderKafkaMapper,
                                   KafkaTemplate<String, OrderChangingKafkaEvent> kafkaTemplate) {
        this.orderKafkaMapper = orderKafkaMapper;
        this.kafkaTemplate = kafkaTemplate;
    }


    @EventListener
    public void handleAfterSaveEvent(AfterSaveEvent<Order> event) {
        Order order = event.getEntity();

        kafkaTemplate.send("orders", orderKafkaMapper.toOrderChangingKafkaEvent(order));
    }

    @KafkaListener(topics = "orders", containerFactory = "orderChangingKafkaEventListenerFactory")
    public void consumeOrderChangingKafkaEvent(OrderChangingKafkaEvent orderChangingKafkaEvent) {
        log.info("Received message: {}", orderChangingKafkaEvent);
    }

}
