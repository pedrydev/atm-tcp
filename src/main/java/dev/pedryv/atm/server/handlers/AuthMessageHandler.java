package dev.pedryv.atm.server.handlers;

import dev.pedryv.atm.messages.LoginRequestMessage;
import dev.pedryv.atm.messages.LoginResponseMessage;
import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.server.services.AuthService;

import java.util.Optional;

public final class AuthMessageHandler implements MessageHandler {
    private final AuthService authService;

    public AuthMessageHandler(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public MessageHandlingResult handle(Message message) {
        if (message instanceof LoginRequestMessage loginRequestMessage) {
            final var account = authService.login(
                    loginRequestMessage.getCardNumber(),
                    loginRequestMessage.getPin());
            final var messageResult = account
                    .map(x -> new LoginResponseMessage(true, x))
                    .orElseGet(() -> new LoginResponseMessage(false, 0));
            return new MessageHandlingResult(true, Optional.of(messageResult));
        }
        return new MessageHandlingResult(false, Optional.empty());
    }
}
