package dev.pedryv.atm.server;

import java.util.Optional;

public interface AccountStorage {
    Optional<Integer> find(String cardNumber, String pin);
}
