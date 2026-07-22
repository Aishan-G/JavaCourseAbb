package Abstraction;
public class CardPayment implements Payable {
    private String cardNumber;
    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public String getCardNumber() {
        return cardNumber;
    }
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount){
        System.out.println("Kart odenisi: " + amount + " AZN" + "\n" + " Kart: " + getCardNumber() + "********");
    }
    @Override
    public String getPaymentType() {
        return "Card";
    }

}
