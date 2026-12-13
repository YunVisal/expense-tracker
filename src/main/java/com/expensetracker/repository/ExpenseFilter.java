package com.expensetracker.repository;

import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;

import java.time.LocalDate;
import java.util.function.Predicate;

public final class ExpenseFilter {
    public static Predicate<Expense> byCategory(Category category) {
        return expense -> expense.category() == category;
    }

    public static Predicate<Expense> amountGreaterThen(double minAmount) {
        return expense -> expense.amount() >= minAmount;
    }

    public static Predicate<Expense> onOrAfter(LocalDate date) {
        return expense -> !expense.date().isBefore(date);
    }
}
