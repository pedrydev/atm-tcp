package dev.pedryv.atm.server;

public final class Transaction {
    final int account;
    final long amount;
    final TransactionType type;

    public Transaction(int account, long amount, TransactionType type) {
        this.account = account;
        this.amount = amount;
        this.type = type;
    }
}
