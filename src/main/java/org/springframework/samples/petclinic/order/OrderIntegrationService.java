package org.springframework.samples.petclinic.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.data.relational.core.mapping.event.AfterSaveEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class OrderIntegrationService {

    private static final Logger log = LoggerFactory.getLogger(OrderIntegrationService.class);
    private final OrderKafkaMapper orderKafkaMapper;

    private final KafkaTemplate<String, OrderKafkaEvent> kafkaTemplate;

    public OrderIntegrationService(OrderKafkaMapper orderKafkaMapper,
                                   KafkaTemplate<String, OrderKafkaEvent> kafkaTemplate) {
        this.orderKafkaMapper = orderKafkaMapper;
        this.kafkaTemplate = kafkaTemplate;
    }


    @Async
    @EventListener
    public void handleAfterSaveEvent(AfterSaveEvent<Order> event) {
        kafkaTemplate.send("order", orderKafkaMapper.toOrderKafkaEvent(event.getEntity()));
    }

    @Async
    @KafkaListener(topics = "order", containerFactory = "orderKafkaEventListenerFactory")
    public void consumeOrderKafkaEvent(OrderKafkaEvent orderKafkaEvent) {
        log.info("Received message: {}", orderKafkaEvent);
    }

}
