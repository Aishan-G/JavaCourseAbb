package Abstraction;

public class CashPayment implements Payable {
    @Override
    public void pay(double amount) {
        System.out.println("Negd Odenis: " + amount + " AZN");
    }

    @Override
    public String getPaymentType() {
        return "Cash";
    }

}
