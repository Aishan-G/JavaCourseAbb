package BankSystem;

public class SavingAccount extends Account implements Printable {
    double interestRate;
    public SavingAccount(String id, String ownerName, double balance, double interestRate) {
        super(id, ownerName, balance);
        this.interestRate = interestRate;
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    public double addInterest() {
        return balance += interestRate;
    }
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " AZN yatırıldı. Balans: " + balance);
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " AZN çəkildi. Balans: " + balance);
        } else {
            System.out.println("Balans kifayət etmir!");
        }
    }

    @Override
    public void getAccount() {
        System.out.println("Əmanət hesabı | Sahib: " + ownerName + " | Balans: " + balance);
    }

    @Override
    public String printStatement() {
        return "Əmanət hesabı | " + ownerName + " | Balans: " + balance;
    }
}
