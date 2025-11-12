package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class BalanceResponseMessage extends Message {
    private long amount;

    @Override
    public MessageType messageType() {
        return MessageType.BalanceResponse;
    }
}
