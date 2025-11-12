package dev.pedryv.atm.server.services;

import java.util.Optional;

public interface AuthService {
    Optional<Integer> login(String cardNumber, String pin);
}
