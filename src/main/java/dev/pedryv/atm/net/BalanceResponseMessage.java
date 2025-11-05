package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class BalanceResponseMessage extends ResponseMessage {
    long amount;

    public BalanceResponseMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        amount = stream.readLong();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        super.serialize(stream);
        stream.writeLong(amount);
    }
}
