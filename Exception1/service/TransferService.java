package Exception1.service;

import Exception1.model.Account;

public interface TransferService {
    void transferMoney(Account sender, Account receiver, double amount);
}
