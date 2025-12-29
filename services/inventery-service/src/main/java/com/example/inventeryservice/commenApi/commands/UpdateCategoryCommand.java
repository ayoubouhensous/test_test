package com.example.inventeryservice.commenApi.commands;

import lombok.Getter;

public class UpdateCategoryCommand extends BaseCommand<String> {
    @Getter private String name;
    @Getter private String description;

    public UpdateCategoryCommand(String id, String name, String description) {
        super(id);
        this.name = name;
        this.description = description;
    }
}