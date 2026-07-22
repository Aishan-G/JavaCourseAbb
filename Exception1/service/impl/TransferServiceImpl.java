package Exception1.service.impl;

import Exception1.enums.Enums;
import Exception1.exceptions.*;
import Exception1.model.Account;
import Exception1.service.TransferService;

public class TransferServiceImpl implements TransferService {

    @Override
    public void transferMoney(Account sender, Account receiver, double amount) {

        if (sender.getAccountId().equals(receiver.getAccountId())) {
            throw new SameAccountTransferException("Sender and receiver accounts are the same: "
                    + sender.getAccountId());
        }

        if (sender.isFrozen()) {
            throw new FrozenAccountException("Sender account frozen : " + sender.getAccountId());
        }

        if (receiver.isFrozen()) {
            throw new FrozenAccountException("Receiver account frozen: " + receiver.getAccountId());
        }

        if (sender.getDailyAmount() + amount > Enums.DAILY_TRANSFER_LIMIT.getValue()) {
            throw new DailyLimitExceedException("Daily transfer limit exceed. Limit: "
                    + Enums.DAILY_TRANSFER_LIMIT.getValue()
                    + (sender.getDailyAmount() + amount) + " AZN");
        }
    }
}
