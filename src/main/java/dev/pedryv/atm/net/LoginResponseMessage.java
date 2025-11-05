package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class LoginResponseMessage extends ResponseMessage {
    private final int account;

    public LoginResponseMessage() {
        super(false);
        account = -1;
    }

    public LoginResponseMessage(int account) {
        super(true);
        this.account = account;
    }

    public LoginResponseMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        account = stream.readInt();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        super.serialize(stream);
        stream.writeInt(account);
    }

    public int getAccount() {
        return account;
    }
}
