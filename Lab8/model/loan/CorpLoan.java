package Lab8.model.loan;

public class CorpLoan extends Loan {
    public CorpLoan(String id, double amount ) {
        super(id, amount );
    }
    @Override
    public double getCommission() {
        return 0.02;
    }


}
