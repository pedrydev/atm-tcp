package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;

public final class DepositMessage extends OperationRequestMessage {
    public DepositMessage(int account, long amount) {
        super(account, amount);
    }

    public DepositMessage(ObjectInputStream stream) throws IOException {
        super(stream);
    }
}
