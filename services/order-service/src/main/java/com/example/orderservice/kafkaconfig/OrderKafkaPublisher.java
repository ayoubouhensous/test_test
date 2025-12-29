package com.example.orderservice.kafkaconfig;


import com.example.orderservice.commenApi.events.OrderCreatedEvent;
import lombok.AllArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrderKafkaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        double total = event.getOrderItems().stream()
                .mapToDouble(item -> item.getUnitPrice() * item.getQuantity() - item.getDiscount())
                .sum();

        String json = String.format(
                "{\"orderId\":\"%s\", \"customerId\":\"%s\", \"total\":%s}",
                event.getId(),
                event.getCustomerId(),
                total
        );

        kafkaTemplate.send("orders-topic", event.getId(), json);
    }

}
