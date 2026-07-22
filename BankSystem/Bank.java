package BankSystem;
public class Bank {
    Account[] accounts = new Account[10];
    int count = 0;

    public void addAccount(Account account) {
        if (count < 10) {
            accounts[count] = account;
            count++;
            System.out.println("Hesab əlavə edildi: " + account.getOwnerName());
        }
    }

    public void removeAccount(String id) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getId().equals(id)) {
                accounts[i] = null;
                System.out.println("Hesab silindi: " + id);
                return;
            }
        }
        System.out.println("Hesab tapılmadı!");
    }

    public double getTotalBalance() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += accounts[i].getBalance();
        }
        return total;
    }

    public Account findAccount(String id) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getId().equals(id)) {
                return accounts[i];
            }
        }
        return null;
    }
}