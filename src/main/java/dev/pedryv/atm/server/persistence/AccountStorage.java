package dev.pedryv.atm.server.persistence;

import java.util.Optional;

public interface AccountStorage {
    Optional<Integer> find(String cardNumber, String pin);
}
