package com.expensetracker.repository;

import com.expensetracker.model.Expense;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ExpenseRepository {
    private final List<Expense> expenseList = new ArrayList<>();

    public void save(Expense expense) {
        Objects.requireNonNull(expense, "Expense must not be null");
        expenseList.add(expense);
    }

    public List<Expense> findAll() {
        return List.copyOf(expenseList);
    }

    public List<Expense> findBy(Predicate<Expense> condition) {
        Objects.requireNonNull(condition, "Condition must not be null");
        List<Expense> result = new ArrayList<>();
        for (var expense : expenseList) {
            if (condition.test(expense)) {
                result.add(expense);
            }
        }

        return result;
    }

    public void forEachMapping(Predicate<Expense> condition, Consumer<Expense> action) {
        Objects.requireNonNull(condition, "Condition must not be null");
        Objects.requireNonNull(action, "Action must not be null");
        for (var expense : expenseList) {
            if (condition.test(expense)) {
                action.accept(expense);
            }
        }
    }
}
