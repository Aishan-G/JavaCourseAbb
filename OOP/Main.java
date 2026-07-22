package OOP;

public class Main {

    public static void main(String[] args) {

        // Hesab yaradilir
        System.out.println("--- Hesab ---");
        BankAccount hesab = new BankAccount("Aysen", 5000);
        hesab.showInfo();
        hesab.deposit(2500);
        hesab.withdraw(1200);
        hesab.showInfo();

        System.out.println();

        // Emanet hesabi yaradilir
        System.out.println("--- Emanet Hesabi ---");
        SavingsAccount emanet = new SavingsAccount("Aysel", 1000, 10);
        emanet.showInfo();
        emanet.addInterest();
        emanet.showInfo();
    }
}