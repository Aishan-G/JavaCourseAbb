package TaskDers.loan;

public class RetailLoan extends Loan {
    //private static final double COMMISSION = 0.05;

    public RetailLoan(int id, double amount) {
        super(id, amount);
    }

    public double getCommission() {
        return getAmount() * 0.05;
    }
}

