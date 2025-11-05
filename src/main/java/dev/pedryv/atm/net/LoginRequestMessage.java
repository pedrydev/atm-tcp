package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class LoginRequestMessage extends Message {
    String cardNumber;
    String pin;

    public LoginRequestMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        cardNumber = stream.readUTF();
        pin = stream.readUTF();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        stream.writeUTF(cardNumber);
        stream.writeUTF(pin);
    }
}
