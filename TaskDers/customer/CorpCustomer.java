package TaskDers.customer;

import TaskDers.DiscountService;
import TaskDers.loan.CorpLoan;

public class CorpCustomer extends Customer implements DiscountService {
   // private static final double DISCOUNT = 0.005;

    public CorpCustomer(int id, String name, CorpLoan loan) {
        super(id, name, loan);
    }

    @Override
    public double discountForLoanCommission(double commission) {
        return commission - (commission * 0.005);
    }

    @Override
    public double discountForPaymentCommission(double commission) {
        return commission - (commission * 0.005);
    }

    @Override
    public double getFinalCommission() {
        CorpLoan corpLoan = (CorpLoan) getLoan();
        return discountForLoanCommission(corpLoan.getCommission());
    }
}

