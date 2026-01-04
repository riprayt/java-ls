import java.io.Serializable; // Allows object serialization for easy saving

public class expense implements Serializable {
    private String category;
    private double amount;
    private String description;

    public expense(String category, double amount, String description) {
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

    // Getters and toString for display
    public double getAmount() { return amount; }
    
    @Override
    public String toString() {
        return String.format("Category: %s | Amount: $%.2f | Desc: %s", category, amount, description);
    }
}