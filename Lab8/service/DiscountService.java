package Lab8.service;

import Lab8.model.customer.Customer;

public interface DiscountService {
    double discountForLoanCommission(Customer customer);
    double discountForLoanPaymentCommission(Customer customer);
}
