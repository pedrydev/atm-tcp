package dev.pedryv.atm.server;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;

public class InMemoryAccountStorage implements AccountStorage {
    private final ArrayList<Account> accounts;

    public InMemoryAccountStorage()
    {
        accounts = new ArrayList<>();
        accounts.add(new Account(1, "4000000000000002", "110"));
    }

    @Override
    public Optional<Integer> find(String cardNumber, String pin) {
        return accounts.stream()
                .filter(x ->
                        Objects.equals(x.cardNumber, cardNumber) &&
                        Objects.equals(x.pin, pin))
                .map(x -> x.id)
                .findAny();
    }
}
