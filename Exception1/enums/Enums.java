package Exception1.enums;

public enum Enums {
    MIN_AGE(18),
    MIN_INCOME(350.0),
    MIN_LOAN(300.0),
    MAX_LOAN(25000.0),
    MIN_LOAN_TERM(6),
    MAX_LOAN_TERM(48),
    DAILY_TRANSFER_LIMIT(1300.5);

    private double value;
    Enums(double value) {
        this.value = value;
    }
    public double getValue() {
        return value;
    }
    public void setValue(double value) {
        this.value = value;
    }

}
