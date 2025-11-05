package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class LoginResponseMessage extends ResponseMessage {
    int account;

    public LoginResponseMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        account = stream.readInt();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        super.serialize(stream);
        stream.writeInt(account);
    }
}
