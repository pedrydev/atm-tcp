package dev.pedryv.atm.server.services;

import dev.pedryv.atm.server.models.Transaction;
import dev.pedryv.atm.server.models.TransactionType;
import dev.pedryv.atm.server.persistence.TransactionStorage;

import java.util.Iterator;
import java.util.logging.Logger;

public final class AtmServiceImpl implements AtmService {
    private final Logger logger = Logger.getLogger(AuthServiceImpl.class.getSimpleName());
    private final TransactionStorage storage;

    public AtmServiceImpl(TransactionStorage storage) {
        this.storage = storage;
    }

    @Override
    public long getBalance(int account) {
        Iterator<Transaction> transactions = storage.load(account);
        long result = 0;
        while (transactions.hasNext())
        {
            Transaction t = transactions.next();
            switch (t.type()) {
                case Deposit -> result += t.amount();
                case Withdraw -> result -= t.amount();
            }
        }
        return result;
    }

    @Override
    public void deposit(int account, long amount) {
        Transaction transaction = new Transaction(account, amount, TransactionType.Deposit);
        storage.save(transaction);
        logger.info("Account " + account + " made a deposit of " + amount);
    }

    @Override
    public boolean withdraw(int account, long amount) {
        if (getBalance(account) < amount)
        {
            logger.warning("Not enough funds in account " + account + " to withdraw " + amount);
            return false;
        }
        Transaction transaction = new Transaction(account, amount, TransactionType.Withdraw);
        storage.save(transaction);
        logger.info("Account " + account + " made a withdraw of " + amount);
        return true;
    }
}
