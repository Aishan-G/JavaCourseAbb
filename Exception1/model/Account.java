package Exception1.model;

public class Account {
    private String accountId;
    private double dailyAmount;
    private boolean frozen;

    public Account(String accountId, double dailyAmount, boolean frozen) {
        this.accountId = accountId;
        this.dailyAmount = dailyAmount;
        this.frozen = frozen;

    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getDailyAmount() {
        return dailyAmount;
    }

    public void setDailyAmount(double dailyAmount) {
        this.dailyAmount = dailyAmount;
    }

    public boolean isFrozen() {
        return frozen;
    }

    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
    }


}
