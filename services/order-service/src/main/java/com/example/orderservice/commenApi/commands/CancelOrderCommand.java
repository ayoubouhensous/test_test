package com.example.orderservice.commenApi.commands;

import lombok.Getter;

public class CancelOrderCommand extends BaseCommand<String> {
    @Getter
    private String reason;

    public CancelOrderCommand(String id, String reason) {
        super(id);
        this.reason = reason;
    }
}