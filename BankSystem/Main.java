package BankSystem;
public class Main {
    public static void main(String[] args) {
        Bank banks = new Bank();

        SavingAccount s1 = new SavingAccount("S001", "Əli", 1000, 5);
        SavingAccount s2 = new SavingAccount("S002", "Leyla", 2000, 4);
        CreditAccount c1 = new CreditAccount("C001", "Vüsal", 500, 1000);

        // Hesab əlavə et
        banks.addAccount(s1);
        banks.addAccount(s2);
        banks.addAccount(c1);

        // Əməliyyatlar
        s1.deposit(500);
        s1.withdraw(200);
        c1.withdraw(1000);  // kredit istifadə edir

        // Ümumi balans
        System.out.println("Ümumi balans: " + banks.getTotalBalance());

        // Hesab tap
        Account found = banks.findAccount("S002");
        if (found instanceof Printable p) {
            System.out.println(p.printStatement());
        }

        // Hamısını çap et
        System.out.println("--- Bütün hesablar ---");
        for (int i = 0; i < banks.count; i++) {
            banks.accounts[i].getAccount();
        }
    }
}
