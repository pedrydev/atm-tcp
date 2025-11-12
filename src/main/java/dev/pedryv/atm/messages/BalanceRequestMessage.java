package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BalanceRequestMessage extends Message {
    private int account;

    @Override
    public MessageType messageType() {
        return MessageType.BalanceRequest;
    }
}
