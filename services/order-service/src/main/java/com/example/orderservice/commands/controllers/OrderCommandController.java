package com.example.orderservice.commands.controllers;

import com.example.orderservice.commenApi.commands.CancelOrderCommand;
import com.example.orderservice.commenApi.commands.CreateOrderCommand;
import com.example.orderservice.commenApi.commands.UpdateOrderStatusCommand;
import com.example.orderservice.commenApi.dto.CancelOrderDTO;
import com.example.orderservice.commenApi.dto.CreateOrderDTO;
import com.example.orderservice.commenApi.dto.UpdateOrderStatusDTO;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/order")
@AllArgsConstructor
public class OrderCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderDTO request) {
        // Convert DTO items to Command items
        var commandItems = request.getOrderItems().stream()
                .map(item -> new CreateOrderCommand.OrderItemDTO(
                        item.getProductId(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getDiscount()
                ))
                .collect(Collectors.toList());

        CompletableFuture<String> result = commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                request.getCustomerId(),
                request.getDeliveryAddress(),
                commandItems
        ));
        return result;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateOrderStatus(@RequestBody UpdateOrderStatusDTO request) {
        CompletableFuture<String> result = commandGateway.send(new UpdateOrderStatusCommand(
                request.getOrderId(),
                request.getStatus()
        ));
        return result;
    }

    @PutMapping("/cancel")
    public CompletableFuture<String> cancelOrder(@RequestBody CancelOrderDTO request) {
        CompletableFuture<String> result = commandGateway.send(new CancelOrderCommand(
                request.getOrderId(),
                request.getReason()
        ));
        return result;
    }

    @GetMapping("/eventStore/{orderId}")
    public Stream eventStore(@PathVariable String orderId) {
        return eventStore.readEvents(orderId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.internalServerError().body(exception.getMessage());
    }
}