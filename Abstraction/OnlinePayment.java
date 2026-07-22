package Abstraction;

import java.io.Serializable;

public class OnlinePayment implements Payable {
    private String email;
    public OnlinePayment(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public void pay(double amount) {
        System.out.println("Online odenis: " + amount + " AZN" + "\n" +  " Email: " + getEmail());
    }
    @Override
    public String getPaymentType() {
        return "Online";
    }
}
