package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class WithdrawMessage extends Message {
    private int account;
    private long amount;

    @Override
    public MessageType messageType() {
        return MessageType.Withdraw;
    }
}
