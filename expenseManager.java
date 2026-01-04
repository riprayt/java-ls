import java.util.ArrayList;
import java.util.List;

public class expenseManager {
    private List<expense> expenses;
    public expenseManager() {
        this.expenses = new ArrayList<>();
    }

    public void addExpense(String category, double amount, String desc) {
        expenses.add(new expense(category, amount, desc));
    }

    public void listExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        // Lambda expression for cleaner iteration
        expenses.forEach(System.out::println);
    }

    public double getTotal() {
        // Stream API: Map to double -> Sum
        return expenses.stream().mapToDouble(expense::getAmount).sum();
    }
    
    public List<expense> getExpenses() { return expenses; }
}