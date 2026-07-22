package BankSystem;

public class CreditAccount extends Account implements Printable {
    private double creditLimit;
    public CreditAccount(String id, String ownerName, double balance, double creditLimit) {
        super(id, ownerName, balance);
        this.creditLimit = creditLimit;
    }
    public double getCreditLimit() {
        return creditLimit;
    }
    public void setCreditLimit(double creditLimit) {
        this.creditLimit = creditLimit;
    }
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " AZN yatırıldı. Balans: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + creditLimit) {
            balance -= amount;
            System.out.println(amount + " AZN çəkildi. Balans: " + balance);
        } else {
            System.out.println("Kredit limiti aşıldı!");
        }
    }

    @Override
    public void getAccount() {
        System.out.println("Kredit hesabı | Sahib: " + ownerName + " | Limit: " + creditLimit);
    }

    @Override
    public String printStatement() {
        return "Kredit hesabı | " + ownerName + " | Balans: " + balance;
    }
    }

