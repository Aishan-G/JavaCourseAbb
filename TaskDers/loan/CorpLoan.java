package TaskDers.loan;

public class CorpLoan extends Loan {
   // private static final double COMMISSION = 0.012;

    public CorpLoan(int id, double amount) {
        super(id, amount);
    }

    public double getCommission() {
        return getAmount() * 0.012;
    }
}

