package Exception1.service.impl;

import Exception1.enums.Enums;
import Exception1.exceptions.*;
import Exception1.model.Customer;
import Exception1.service.LoanService;

public class LoanServiceImpl implements LoanService {

    @Override
    public void validateCredit(Customer customer, int termMonths) {

        if (customer.getAge() < Enums.MIN_AGE.getValue()) {
            throw new UnderAgeExceptions("Age must be 18. Age: " + customer.getAge());
        }

        if (customer.getMonthlyIncome() < Enums.MIN_INCOME.getValue()) {
            throw new InsufficiantIncomeException("Income min " + Enums.MIN_INCOME.getValue()
                    + "  Current income: " + customer.getMonthlyIncome());
        }

        if (customer.getLoan() < Enums.MIN_LOAN.getValue()
                || customer.getLoan() > Enums.MAX_LOAN.getValue()) {
            throw new CreditAmountOutOfRangeException(" Loan "
                    + Enums.MIN_LOAN.getValue() + " - " + Enums.MAX_LOAN.getValue()
                    + customer.getLoan());
        }

        if (customer.isHasActiveOverdueLoan()) {
            throw new ActiveOverdueLoanException("Customer has active overdue loan");
        }

        if (termMonths < Enums.MIN_LOAN_TERM.getValue()
                || termMonths > Enums.MAX_LOAN_TERM.getValue()) {
            throw new InvalidLoanTermException("Loan term  "
                    +  Enums.MIN_LOAN_TERM.getValue() + " - "
                    +  Enums.MAX_LOAN_TERM.getValue()
                    + termMonths + " months");
        }
    }
}
