package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;

public final class WithdrawMessage extends OperationRequestMessage {
    public WithdrawMessage(int account, long amount) {
        super(account, amount);
    }

    public WithdrawMessage(ObjectInputStream stream) throws IOException {
        super(stream);
    }
}
