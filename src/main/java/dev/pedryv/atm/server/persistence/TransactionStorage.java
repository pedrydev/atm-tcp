package dev.pedryv.atm.server.persistence;

import dev.pedryv.atm.server.models.Transaction;

import java.util.Iterator;

public interface TransactionStorage {
    Iterator<Transaction> load(int account);
    void save(Transaction transaction);
}
