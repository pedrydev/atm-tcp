package dev.pedryv.atm.server.models;

public record Transaction(int account, long amount, TransactionType type) { }
