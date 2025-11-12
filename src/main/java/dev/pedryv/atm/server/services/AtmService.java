package dev.pedryv.atm.server.services;

public interface AtmService {
    long getBalance(int account);
    void deposit(int account, long amount);
    boolean withdraw(int account, long amount);
}
