package dev.pedryv.net;

import java.io.IOException;
import java.io.ObjectInputStream;

public final class WithdrawMessage extends OperationRequestMessage {
    public WithdrawMessage(ObjectInputStream stream) throws IOException {
        super(stream);
    }
}
