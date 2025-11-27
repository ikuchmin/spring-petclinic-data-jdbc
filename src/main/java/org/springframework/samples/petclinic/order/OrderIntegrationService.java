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

    private final KafkaTemplate<String, OrderKafkaDto> kafkaTemplate;

    public OrderIntegrationService(OrderIntegrationMapper orderIntegrationMapper,
                                   KafkaTemplate<String, OrderKafkaDto> kafkaTemplate) {
        this.orderIntegrationMapper = orderIntegrationMapper;
        this.kafkaTemplate = kafkaTemplate;
    }


    @EventListener
    @Async
    public void handleAfterSaveEvent(AfterSaveEvent<Order> event) {
        kafkaTemplate.send("orders", orderIntegrationMapper.toOrderKafkaDto(event.getEntity()));
    }

    @KafkaListener(topics = "orders", containerFactory = "orderKafkaDtoListenerFactory")
    public void consumeOrderKafkaDto(OrderKafkaDto orderKafkaDto) {
        log.info("Received order: {}", orderKafkaDto);
    }

}
