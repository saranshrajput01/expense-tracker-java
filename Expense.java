public class Expense {
    private String category;
    private double amount;
    private String type;
    private String month;

    public Expense(String category, double amount, String type, String month) {
        this.category = category;
        this.amount = amount;
        this.type = type;
        this.month = month;
    }

    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public String getMonth() { return month; }
}