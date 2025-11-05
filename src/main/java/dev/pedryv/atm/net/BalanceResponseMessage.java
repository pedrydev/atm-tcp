package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class BalanceResponseMessage extends ResponseMessage {
    private final long amount;

    public BalanceResponseMessage(long amount) {
        super(true);
        this.amount = amount;
    }

    public BalanceResponseMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        amount = stream.readLong();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        super.serialize(stream);
        stream.writeLong(amount);
    }

    public long getAmount() {
        return amount;
    }
}
