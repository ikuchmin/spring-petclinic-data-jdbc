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
    private final OrderIntegrationMapper orderIntegrationMapper;

    private final KafkaTemplate<String, OrderChangedKafkaEvent> kafkaTemplate;

    public OrderIntegrationService(OrderIntegrationMapper orderIntegrationMapper,
                                   KafkaTemplate<String, OrderChangedKafkaEvent> kafkaTemplate) {
        this.orderIntegrationMapper = orderIntegrationMapper;
        this.kafkaTemplate = kafkaTemplate;
    }


    @Async
    @EventListener
    public void handleAfterSaveEvent(AfterSaveEvent<Order> event) {
        kafkaTemplate.send("visit", orderIntegrationMapper.toOrderChangedKafkaEvent(event.getEntity()));
    }

    @KafkaListener(topics = "visit", containerFactory = "orderChangedKafkaEventListenerFactory")
    public void consumeOrderChangedKafkaEvent(OrderChangedKafkaEvent orderChangedKafkaEvent) {
        log.info("Received message: {}", orderChangedKafkaEvent);
    }

}
