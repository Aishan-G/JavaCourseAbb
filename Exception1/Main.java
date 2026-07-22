package Exception1;

import Exception1.model.Account;
import Exception1.model.Customer;
import Exception1.service.impl.LoanServiceImpl;
import Exception1.service.impl.TransferServiceImpl;

public class Main {

    public static void main(String[] args) {

        LoanServiceImpl loanService = new LoanServiceImpl();
        TransferServiceImpl transferService = new TransferServiceImpl();

        testLoan(loanService, new Customer(16, 800, 5000, false), 12, "Yas kicikdir");

        testLoan(loanService, new Customer(25, 200, 5000, false), 12, "Gelir azdir");

        testLoan(loanService, new Customer(30, 1500, 30000, false), 12, "Mebleg boyukdur");

        testLoan(loanService, new Customer(28, 900, 8000, true), 24, "Gecikmis kredit var");

        testLoan(loanService, new Customer(35, 1200, 10000, false), 60, "Muddet sehvdir");

        testLoan(loanService, new Customer(32, 1800, 15000, false), 24, "Ugurlu");


        Account acc1 = new Account("AZ001", 0, false);
        Account acc2 = new Account("AZ002", 1200, false);
        Account acc3 = new Account("AZ003", 0, true);

        testTransfer(transferService, acc1, acc1, 200, "Eyni hesab");

        testTransfer(transferService, acc3, acc1, 200, "Sender frozen");

        testTransfer(transferService, acc1, acc3, 200, "receiver frozen");

        testTransfer(transferService, acc2, acc1, 200, "Gundelik limit coxdu");

        testTransfer(transferService, acc1, acc2, 500, "Ugurlu");
    }

    private static void testLoan(LoanServiceImpl service, Customer customer, int term, String label) {
        System.out.print(label + ": ");
        try {
            service.validateCredit(customer, term);
            System.out.println("Accepted");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testTransfer(TransferServiceImpl service, Account sender, Account receiver,
                                     double amount, String label) {
        System.out.print(label + ": ");
        try {
            service.transferMoney(sender, receiver, amount);
            System.out.println("Transfer successful");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
