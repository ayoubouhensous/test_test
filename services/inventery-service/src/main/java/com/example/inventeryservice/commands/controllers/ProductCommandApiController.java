package com.example.inventeryservice.commands.controllers;

import com.example.inventeryservice.commenApi.commands.CreateProductCommand;
import com.example.inventeryservice.commenApi.commands.UpdateProductQuantityCommand;
import com.example.inventeryservice.commenApi.commands.UpdateProductStatusCommand;
import com.example.inventeryservice.commenApi.dto.CreateProductDTO;
import com.example.inventeryservice.commenApi.dto.UpdateProductQuantityDTO;
import com.example.inventeryservice.commenApi.dto.UpdateProductStatusDTO;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/product")
@AllArgsConstructor
public class ProductCommandApiController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createProduct(@RequestBody CreateProductDTO request) {
        CompletableFuture<String> result = commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.price(),
                request.quantity(),
                request.categoryId()
        ));
        return result;
    }

    @PutMapping("/updateQuantity")
    public CompletableFuture<String> updateProductQuantity(@RequestBody UpdateProductQuantityDTO request) {
        CompletableFuture<String> result = commandGateway.send(new UpdateProductQuantityCommand(
                request.getProductId(),
                request.getQuantity()
        ));
        return result;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateProductStatus(@RequestBody UpdateProductStatusDTO request) {
        CompletableFuture<String> result = commandGateway.send(new UpdateProductStatusCommand(
                request.getProductId(),
                request.getStatus()
        ));
        return result;
    }

    @GetMapping("/eventStore/{productId}")
    public Stream eventStore(@PathVariable String productId) {
        return eventStore.readEvents(productId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.internalServerError().body(exception.getMessage());
    }
}