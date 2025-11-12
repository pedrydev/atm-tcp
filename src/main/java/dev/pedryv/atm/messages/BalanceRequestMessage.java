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
public class BalanceRequestMessage extends Message {
    private int account;

    @Override
    public void deserialize(final DataInputStream in) throws IOException {
        this.account = in.readInt();
    }

    @Override
    public void serialize(final DataOutputStream out) throws IOException {
        out.writeInt(account);
    }
}
