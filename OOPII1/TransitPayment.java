package OOPII1;

class TransitPayment extends Payment {

    public TransitPayment(double amount, String transactionId) {
        super(amount, transactionId);
    }

    @Override
    public double calculateCommission() {
        double amount = getAmount();
        if (amount <= 100) return 0.50;
        else if (amount <= 500) return 1.00;
        else if (amount <= 2000) return 2.50;
        else return amount * 0.002;   // 0.2%
    }
}
