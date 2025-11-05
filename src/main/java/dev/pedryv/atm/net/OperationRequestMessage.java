package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public abstract class OperationRequestMessage extends Message {
    int account;
    long amount;

    public OperationRequestMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        account = stream.readInt();
        amount = stream.readLong();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        stream.writeInt(account);
        stream.writeLong(amount);
    }
}
