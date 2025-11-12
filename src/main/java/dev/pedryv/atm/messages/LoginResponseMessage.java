package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class LoginResponseMessage extends Message {
    private boolean success;
    private int account;

    @Override
    public MessageType messageType() {
        return MessageType.LoginResponse;
    }
}
