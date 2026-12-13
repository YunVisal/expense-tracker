import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseFilter;
import com.expensetracker.repository.ExpenseRepository;

import java.time.LocalDate;
import java.util.UUID;
import java.util.function.Supplier;

public class Main {
    static void main() {
        var repo = new ExpenseRepository();

        Supplier<String> idGenerator = () -> UUID.randomUUID().toString().substring(0,8);

        repo.save(new Expense(idGenerator.get(), "Groceries", 85.50, Category.FOOD, LocalDate.now().minusDays(2)));
        repo.save(new Expense(idGenerator.get(), "Monthly Rent", 1200.00, Category.RENT, LocalDate.now().minusDays(5)));
        repo.save(new Expense(idGenerator.get(), "Coffee", 4.75, Category.FOOD, LocalDate.now()));
        repo.save(new Expense(idGenerator.get(), "Movie Tickets", 32.00, Category.ENTERTAINMENT, LocalDate.now().minusDays(1)));

        System.out.println("--- Food Expenses > $20 ---");
        var bigFoodExpense = repo.findBy(ExpenseFilter.byCategory(Category.FOOD).and(ExpenseFilter.amountGreaterThen(20)));
        bigFoodExpense.forEach(System.out::println);

        System.out.println("\n--- Recent Expenses (Last 2 Days) ---");
        repo.forEachMapping(ExpenseFilter.onOrAfter(LocalDate.now().minusDays(2)), System.out::println);
    }
}
