package dev.pedryv.atm.server.persistence;

import dev.pedryv.atm.server.models.Transaction;

import java.util.ArrayList;
import java.util.Iterator;

public class InMemoryTransactionStorage implements TransactionStorage {
    private final ArrayList<Transaction> transactions = new ArrayList<>();

    @Override
    public Iterator<Transaction> load(int account) {
        return transactions.stream()
                .filter(x -> x.account() == account)
                .iterator();
    }

    @Override
    public void save(Transaction transaction) {
        transactions.add(transaction);
    }
}
