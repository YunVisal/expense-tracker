package com.expensetracker.model;

import java.time.LocalDate;
import java.util.Objects;

public record Expense(
        String id,
        String description,
        double amount,
        Category category,
        LocalDate date
) {
    public Expense {
        Objects.requireNonNull(id, "ID cannot be null");
        Objects.requireNonNull(description, "Description cannot be null");
        Objects.requireNonNull(category, "Category cannot be null");
        Objects.requireNonNull(date, "Date cannot be null");

        if(description.isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }

        if(amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
}

