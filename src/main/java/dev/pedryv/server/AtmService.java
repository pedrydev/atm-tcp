package dev.pedryv.server;

public interface AtmService {
    long getBalance(int account);
    void deposit(int account, long amount);
    boolean withdraw(int account, long amount);
}
