package OOP;

public class BankAccount {

    private String owner;
    private double balance;

    // Constructor
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Getter
    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    // Setter (melumat dəyismek ucun)
    public void setOwner(String owner) {
        this.owner = owner;
    }

    // medaxil etmek ucun
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Mebleg 0-dan boyuk olmalidir");
            return;
        }
        balance = balance + amount;
        System.out.println(amount + " AZN medaxil edildi.");
    }

    // mexaric etmek ucu
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Balans kifayet qeder deyil");
            return;
        }
        balance = balance - amount;
        System.out.println(amount + " AZN mexaric edildi.");
    }

    // Melumatlari gosterir
    public void showInfo() {
        System.out.println("Ad : " + owner);
        System.out.println("Balans: " + balance + " AZN");
    }
}