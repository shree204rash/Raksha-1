import java.util.ArrayList;
import java.util.List;

// 1. Model Class (Represents a single row in your SQL 'transactions' table)
class Transaction {
    String type;      // "INCOME" or "EXPENSE"
    String category;
    double amount;
    String note;

    public Transaction(String type, String category, double amount, String note) {
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.note = note;
    }
}

// 2. Service Class (Handles all business logic and calculations)
class ExpenseManager {
    private List<Transaction> transactions = new ArrayList<>();
    private double monthlyBudget;

    public ExpenseManager(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    public void addTransaction(String type, String category, double amount, String note) {
        transactions.add(new Transaction(type, category, amount, note));
    }

    public void printSummary() {
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.type.equals("INCOME")) {
                totalIncome += t.amount;
            } else {
                totalExpense += t.amount;
            }
        }

        double balance = totalIncome - totalExpense;

        System.out.println("=== EXPENSE TRACKER SUMMARY ===");
        System.out.println("Total Income:      Rs. " + totalIncome);
        System.out.println("Total Expense:     Rs. " + totalExpense);
        System.out.println("Remaining Balance: Rs. " + balance);

        // Budget Alert Check
        if (totalExpense > monthlyBudget) {
            System.out.println("ALERT: You have exceeded your monthly budget of Rs. " + monthlyBudget + "!");
        } else {
            System.out.println("Budget Status: Within your Rs. " + monthlyBudget + " limit.");
        }
    }
}

// 3. Main Class (Runs the application)
public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager(5000.00);

        // Adding the exact same sample data from your SQL step
        manager.addTransaction("INCOME", "Pocket Money", 5000.00, "Monthly allowance");
        manager.addTransaction("EXPENSE", "Food", 120.00, "Lunch at canteen");
        manager.addTransaction("EXPENSE", "Travel", 60.00, "BMTC bus pass/ticket");
        manager.addTransaction("EXPENSE", "College", 250.00, "Record book and printouts");
        manager.addTransaction("EXPENSE", "Food", 180.00, "Evening snacks");

        manager.printSummary();
    }
}
