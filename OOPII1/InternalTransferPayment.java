package OOPII1;

class InternalTransferPayment extends Payment {

    public InternalTransferPayment(double amount, String transactionId) {
        super(amount, transactionId);
    }

    @Override
    public double calculateCommission() {
        return 0.00;
    }
}
