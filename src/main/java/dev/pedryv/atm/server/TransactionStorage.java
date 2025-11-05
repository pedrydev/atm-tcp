package dev.pedryv.atm.server;

import java.util.Iterator;

public interface TransactionStorage {
    Iterator<Transaction> load(int account);
    void save(Transaction transaction);
}
