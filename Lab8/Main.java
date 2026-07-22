package Lab8;

import Lab8.model.customer.CorpCustomer;
import Lab8.model.customer.Customer;
import Lab8.model.customer.RetailCustomer;
import Lab8.model.loan.CorpLoan;
import Lab8.model.loan.Loan;
import Lab8.model.loan.RetailLoan;
import Lab8.service.DiscountService;
import Lab8.service.impl.DiscountServiceImpl;
import Practice1.service.SalaryService;
import Practice1.service.impl.SalaryServiceImpl;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        DiscountService discountService = new DiscountServiceImpl();
        Loan corpLoan1 = new CorpLoan("L-01", 100000.0 );
        Loan retailLoan1 = new RetailLoan("L-02", 20000.0 );

        Customer customer1 = new CorpCustomer("C-01", "Ali Mammadov", corpLoan1 );
        Customer customer2 = new RetailCustomer("C-02", "Aysel Huseynova", retailLoan1);

        List<Customer> customers = new ArrayList<>();
        customers.add(customer1);
        customers.add(customer2);



        for (Customer customer : customers) {
            double finalCommission = discountService.discountForLoanCommission(customer);
            System.out.println("Musteri: " +  customer.getName() + " | Kredit meblegi: "
                    +  customer.getLoan().getAmount() + " | Kommissiya: " + finalCommission);
             ;
        }

    }
}
