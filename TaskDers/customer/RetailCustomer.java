package TaskDers.customer;

import TaskDers.DiscountService;
import TaskDers.loan.RetailLoan;

public class RetailCustomer extends Customer implements DiscountService {
    //private static final double DISCOUNT = 0.02;

    public RetailCustomer(int id, String name, RetailLoan loan) {
        super(id, name, loan);
    }

    @Override
    public double discountForLoanCommission(double commission) {
        return commission - (commission * 0.02);
    }

    @Override
    public double discountForPaymentCommission(double commission) {
        return commission - (commission * 0.02);
    }

    @Override
    public double getFinalCommission() {
        RetailLoan retailLoan = (RetailLoan) getLoan();
        return discountForLoanCommission(retailLoan.getCommission());
    }
}

