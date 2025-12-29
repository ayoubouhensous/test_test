package com.example.inventeryservice.commands.controllers;

import com.example.inventeryservice.commenApi.commands.CreateCategoryCommand;
import com.example.inventeryservice.commenApi.commands.UpdateCategoryCommand;
import com.example.inventeryservice.commenApi.dto.CreateCategoryDTO;
import com.example.inventeryservice.commenApi.dto.UpdateCategoryDTO;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/category")
@AllArgsConstructor
public class CategoryCommandApiController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryDTO request) {
        CompletableFuture<String> result = commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.description()
        ));
        return result;
    }

    @PutMapping("/update")
    public CompletableFuture<String> updateCategory(@RequestBody UpdateCategoryDTO request) {
        CompletableFuture<String> result = commandGateway.send(new UpdateCategoryCommand(
                request.getCategoryId(),
                request.getName(),
                request.getDescription()
        ));
        return result;
    }

    @GetMapping("/eventStore/{categoryId}")
    public Stream eventStore(@PathVariable String categoryId) {
        return eventStore.readEvents(categoryId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.internalServerError().body(exception.getMessage());
    }
}