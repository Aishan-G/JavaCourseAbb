package Abstraction;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
       List< Payable> payments = new ArrayList<>();

       payments.add(new CashPayment ());
       payments.add(new CardPayment("55220993"));
       payments.add(new OnlinePayment ("moonglad@gmail.com"));

       for(Payable p :payments){
           System.out.println("Payment: " +p.getPaymentType());
           p.pay(500.0);

       }




    }
}
