package com.example.orderservice.query.service;

import com.example.orderservice.commenApi.events.OrderCanceledEvent;
import com.example.orderservice.commenApi.events.OrderCreatedEvent;
import com.example.orderservice.commenApi.events.OrderStatusUpdatedEvent;
import com.example.orderservice.query.entities.Order;
import com.example.orderservice.query.entities.OrderLine;
import com.example.orderservice.query.repo.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class OrderEventHandlerService {

    private OrderRepository orderRepository;

    @EventHandler
    public void on(OrderCreatedEvent event, EventMessage<OrderCreatedEvent> eventMessage) {
        log.info("**********************");
        log.info("OrderCreatedEvent received for order: {}", event.getId());

        Order order = Order.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .orderDate(eventMessage.getTimestamp())
                .deliveryAddress(event.getDeliveryAddress())
                .status(event.getStatus())
                .orderLines(new ArrayList<>())
                .build();

        // Create order lines
        List<OrderLine> orderLines = new ArrayList<>();
        double totalAmount = 0.0;

        for (OrderCreatedEvent.OrderItemEvent item : event.getOrderItems()) {
            double lineTotal = (item.getUnitPrice() * item.getQuantity()) - item.getDiscount();
            totalAmount += lineTotal;

            OrderLine orderLine = OrderLine.builder()
                    .productId(item.getProductId())
                    .quantity(item.getQuantity())
                    .unitPrice(item.getUnitPrice())
                    .discount(item.getDiscount())
                    .totalPrice(lineTotal)
                    .order(order)
                    .build();

            orderLines.add(orderLine);
        }

        order.setOrderLines(orderLines);
        order.setTotalAmount(totalAmount);

        orderRepository.save(order);
        log.info("Order {} saved successfully with {} items", order.getId(), orderLines.size());
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        log.info("**********************");
        log.info("OrderStatusUpdatedEvent received for order: {}", event.getId());

        orderRepository.findById(event.getId()).ifPresent(order -> {
            order.setStatus(event.getStatus());
            orderRepository.save(order);
            log.info("Order {} status updated to {}", order.getId(), event.getStatus());
        });
    }

    @EventHandler
    public void on(OrderCanceledEvent event) {
        log.info("**********************");
        log.info("OrderCanceledEvent received for order: {}", event.getId());

        orderRepository.findById(event.getId()).ifPresent(order -> {
            order.setStatus(com.example.orderservice.commenApi.enums.OrderStatus.CANCELED);
            orderRepository.save(order);
            log.info("Order {} has been canceled. Reason: {}", order.getId(), event.getReason());
        });
    }
}