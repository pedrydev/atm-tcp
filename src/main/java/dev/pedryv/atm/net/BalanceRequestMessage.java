package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class BalanceRequestMessage extends Message {
    private final int account;

    public BalanceRequestMessage(int account) {
        this.account = account;
    }

    public BalanceRequestMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        account = stream.readInt();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        stream.writeInt(account);
    }

    public int getAccount() {
        return account;
    }
}
