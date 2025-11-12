package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class LoginRequestMessage extends Message {
    private String cardNumber;
    private String pin;

    @Override
    public MessageType messageType() {
        return MessageType.LoginRequest;
    }
}
