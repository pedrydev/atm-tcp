package dev.pedryv.server;

import java.util.Optional;

public interface AuthService {
    Optional<Integer> login(String cardNumber, String pin);
}
