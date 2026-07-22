package Task10p1.model;
public class TransferLog {
    public double amount;
    public String TxId;

    public TransferLog(double amount, String txId) {
        this.amount = amount;
        this.TxId = txId;
    }
    @Override
    public String toString() {
        return " {" + "amount=" + amount + ", TxId=" + TxId + '}';
    }
}