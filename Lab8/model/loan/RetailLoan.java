package Lab8.model.loan;

public class RetailLoan extends Loan {
    public RetailLoan(String id, double amount ) {
        super(id, amount );
    }
    @Override
    public double getCommission() {
        return 0.5;
    }
}
