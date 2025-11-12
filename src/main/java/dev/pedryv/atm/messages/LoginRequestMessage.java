package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public final class LoginRequestMessage extends Message {
    private String cardNumber;
    private String pin;

    @Override
    public void deserialize(final DataInputStream in) throws IOException {
        this.cardNumber = in.readUTF();
        this.pin = in.readUTF();
    }

    @Override
    public void serialize(final DataOutputStream out) throws IOException {
        out.writeUTF(this.cardNumber);
        out.writeUTF(this.pin);
    }
}
