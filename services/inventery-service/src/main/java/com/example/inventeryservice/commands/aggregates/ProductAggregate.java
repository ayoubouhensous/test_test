package com.example.inventeryservice.commands.aggregates;


import com.example.inventeryservice.commenApi.commands.CreateProductCommand;
import com.example.inventeryservice.commenApi.commands.UpdateProductQuantityCommand;
import com.example.inventeryservice.commenApi.commands.UpdateProductStatusCommand;
import com.example.inventeryservice.commenApi.enums.ProductStatus;
import com.example.inventeryservice.commenApi.events.ProductCreatedEvent;
import com.example.inventeryservice.commenApi.events.ProductQuantityUpdatedEvent;
import com.example.inventeryservice.commenApi.events.ProductStatusUpdatedEvent;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ProductAggregate {

    @AggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;

    public ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.getPrice() < 0) throw new RuntimeException("Price cannot be negative");
        if (command.getQuantity() < 0) throw new RuntimeException("Quantity cannot be negative");

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                ProductStatus.DISPONIBLE,
                command.getCategoryId()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.productId = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.status = event.getStatus();
        this.categoryId = event.getCategoryId();
    }

    @CommandHandler
    public void handle(UpdateProductQuantityCommand command) {
        if (command.getQuantity() < 0) throw new RuntimeException("Quantity cannot be negative");

        AggregateLifecycle.apply(new ProductQuantityUpdatedEvent(
                command.getId(),
                command.getQuantity()
        ));
    }

    @EventSourcingHandler
    public void on(ProductQuantityUpdatedEvent event) {
        this.quantity = event.getQuantity();
        // Auto-update status based on quantity
        if (this.quantity == 0) {
            this.status = ProductStatus.RUPTURE;
        } else {
            this.status = ProductStatus.DISPONIBLE;
        }
    }

    @CommandHandler
    public void handle(UpdateProductStatusCommand command) {
        AggregateLifecycle.apply(new ProductStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(ProductStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }
}