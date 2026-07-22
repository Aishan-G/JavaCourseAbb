package Exception1.service;

import Exception1.model.Customer;

public interface LoanService {
    void validateCredit(Customer customer, int termMonths);
}
