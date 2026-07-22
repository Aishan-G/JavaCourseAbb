package TaskDers.loan;
public class Loan {
    private int id;
    private double amount;

    public Loan(int id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
}
