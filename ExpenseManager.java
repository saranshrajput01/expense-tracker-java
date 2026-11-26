import java.util.*;

public class ExpenseManager {
    private List<Expense> list = new ArrayList<>();
    private String user;

    public ExpenseManager(String user) {
        this.user = user;
    }

    public void addExpense(Expense e) {
        list.add(e);
    }

    public List<Expense> getAll() {
        return list;
    }

    public double getTotalIncome() {
        return list.stream()
                .filter(e -> e.getType().equals("Income"))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public double getTotalExpense() {
        return list.stream()
                .filter(e -> e.getType().equals("Expense"))
                .mapToDouble(Expense::getAmount)
                .sum();
    }
}