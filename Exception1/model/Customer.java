package Exception1.model;

public class Customer {
    private int age;
    private double monthlyIncome;
    private double loan;
    public boolean hasActiveOverdueLoan;

    public Customer(int age, double monthlyIncome, double loan, boolean hasActiveOverdueLoan) {
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.loan = loan;
        this.hasActiveOverdueLoan = hasActiveOverdueLoan;
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public double getLoan() {
        return loan;
    }

    public void setLoan(double loan) {
        this.loan = loan;
    }

    public boolean isHasActiveOverdueLoan() {
        return hasActiveOverdueLoan;
    }

    public void setHasActiveLoan(boolean hasActiveLoan) {
        this.hasActiveOverdueLoan = hasActiveLoan;
    }


}
