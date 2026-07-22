package OOPII1;

abstract class Payment {

    private double amount;
    private String transactionId;

    public Payment(double amount, String transactionId) {
        this.amount = amount;
        this.transactionId = transactionId;
    }

    public double getAmount() {
        return amount;
    }
    public String getTransactionId() {
        return transactionId;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    public abstract double calculateCommission();


    @Override
public String toString() {
    return "Payment{" +
            "amount=" + amount +
            ", transactionId='" + transactionId + '\'' +
            ", commission=" + calculateCommission() +
            '}';
}
}


