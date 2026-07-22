package Lab8.model.customer;

import Lab8.model.loan.Loan;

public class RetailCustomer extends Customer {
    public RetailCustomer(String id, String name, Loan loan ) {
        super(id, name, loan );
    }
    @Override
    public double getDiscount(){
        return 0.012;
    }
}
