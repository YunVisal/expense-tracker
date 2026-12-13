import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;

import java.time.LocalDate;

public class Main {
    static void main() {
        var coffee = new Expense("1", "Expresso", 4.5, Category.FOOD, LocalDate.now());
        System.out.println("Created: " + coffee);
    }
}
