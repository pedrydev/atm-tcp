package dev.pedryv.atm.server;

import dev.pedryv.atm.net.LoginRequestMessage;
import dev.pedryv.atm.net.LoginResponseMessage;
import dev.pedryv.atm.net.Message;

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
                    .map(x -> new LoginResponseMessage(x, true))
                    .orElseGet(LoginResponseMessage::new);
            return new MessageHandlingResult(true, Optional.of(messageResult));
        }
        return new MessageHandlingResult(false, Optional.empty());
    }
}
