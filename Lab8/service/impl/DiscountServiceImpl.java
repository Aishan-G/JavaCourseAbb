package Lab8.service.impl;

import Lab8.model.customer.Customer;
import Lab8.service.DiscountService;

public class DiscountServiceImpl implements DiscountService {
    @Override
    public double discountForLoanCommission(Customer customer) {
        double commissionAmount = customer.getLoan().getAmount() * customer.getLoan().getCommission();
                double discountCommission = commissionAmount * customer.getDiscount();
        return commissionAmount - discountCommission ;
    }
@Override
public double discountForLoanPaymentCommission(Customer customer) {
        return 0;
}

}
