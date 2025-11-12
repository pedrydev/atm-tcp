package dev.pedryv.atm.server.services;

import dev.pedryv.atm.server.persistence.AccountStorage;

import java.util.Optional;
import java.util.logging.Logger;

public final class AuthServiceImpl implements AuthService {
    private final Logger logger = Logger.getLogger(AuthServiceImpl.class.getSimpleName());
    private final AccountStorage storage;

    public AuthServiceImpl(AccountStorage storage) {
        this.storage = storage;
    }

    @Override
    public Optional<Integer> login(String cardNumber, String pin) {
        if (cardNumber.length() != 15 && cardNumber.length() != 16)
        {
            logger.info(STR."Attempt to login with malformed card number: \{cardNumber}");
            return Optional.empty();
        }
        if (pin.length() < 3 || pin.length() > 4)
        {
            logger.info(STR."Attempt to login with malformed pin: \{pin}");
            return Optional.empty();
        }
        logger.info(STR."Login attempt. Account: \{cardNumber.substring(12)}");
        Optional<Integer> account = storage.find(cardNumber, pin);
        if (account.isEmpty()) {
            logger.info("Login attempt failed");
        }
        return account;
    }
}
