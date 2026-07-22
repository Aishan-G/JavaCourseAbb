package TaskDers;

import TaskDers.customer.CorpCustomer;
import TaskDers.customer.Customer;
import TaskDers.customer.RetailCustomer;
import TaskDers.loan.CorpLoan;
import TaskDers.loan.RetailLoan;

public class Main {
    public static void main(String[] args) {
        CorpLoan corpLoan1 = new CorpLoan(1, 10000);
        CorpCustomer corpCustomer1 = new CorpCustomer(1, "Ali", corpLoan1);

        CorpLoan corpLoan2 = new CorpLoan(2, 20000);
        CorpCustomer corpCustomer2 = new CorpCustomer(2, "Vusal", corpLoan2);

        RetailLoan retailLoan1 = new RetailLoan(3, 5000);
        RetailCustomer retailCustomer1 = new RetailCustomer(3, "Nigar", retailLoan1);

        RetailLoan retailLoan2 = new RetailLoan(4, 8000);
        RetailCustomer retailCustomer2 = new RetailCustomer(4, "Kamran", retailLoan2);

        Customer[] customers = {corpCustomer1, corpCustomer2, retailCustomer1, retailCustomer2};

        for (Customer c : customers) {
            System.out.println("Customer: " + c.getName() + " | Final Commission: " + c.getFinalCommission());
        }
    }
}