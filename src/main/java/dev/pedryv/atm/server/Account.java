package dev.pedryv.atm.server;

public final class Account {
    final int id;
    final String cardNumber;
    final String pin;

    public Account(int id, String cardNumber, String pin) {

        this.id = id;
        this.cardNumber = cardNumber;
        this.pin = pin;
    }
}
