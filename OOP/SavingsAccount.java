package OOP;

public class SavingsAccount extends BankAccount {

    private double interestRate; //faiz

    // Constructor
    public SavingsAccount(String owner, double balance, double interestRate) {
        super(owner, balance); // BankAccount-un constructor-unu call edir
        this.interestRate = interestRate;
    }

    // Getter / Setter
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Faiz elave edilir
    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Faiz elave edildi: " + interest + " AZN");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Faiz: " + interestRate + "%");
    }
}