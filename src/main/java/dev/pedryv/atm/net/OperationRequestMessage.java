package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public abstract class OperationRequestMessage extends Message {
    private final int account;
    private final long amount;

    protected OperationRequestMessage(int account, long amount) {
        this.account = account;
        this.amount = amount;
    }

    protected OperationRequestMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        account = stream.readInt();
        amount = stream.readLong();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        stream.writeInt(account);
        stream.writeLong(amount);
    }

    public int getAccount() {
        return account;
    }

    public long getAmount() {
        return amount;
    }
}
