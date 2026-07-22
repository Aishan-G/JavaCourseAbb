package OOPII1;

class AzipsPayment extends Payment { //AZIPS odenisi:  0.30 AZN - ve 0.5%i

    public AzipsPayment(double amount, String transactionId) {
        super(amount, transactionId);
    }

    @Override
    public double calculateCommission() {
        return 0.30 + getAmount() * 0.005;
    }
}
