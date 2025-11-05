package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class LoginRequestMessage extends Message {
    private final String cardNumber;
    private final String pin;

    public LoginRequestMessage(String cardNumber, String pin) {
        this.cardNumber = cardNumber;
        this.pin = pin;
    }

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

    public String getCardNumber() {
        return cardNumber;
    }

    public String getPin() {
        return pin;
    }
}
