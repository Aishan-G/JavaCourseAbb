package OOPII1;

class XohksPayment extends Payment {// XOHKS odenisi: meblegin 1%-i, min 0.50

    public XohksPayment(double amount, String transactionId) {
        super(amount, transactionId);
    }

    @Override
    public double calculateCommission() {
        double commission = getAmount() * 0.01;
        return Math.max(commission, 0.50);
    }
}