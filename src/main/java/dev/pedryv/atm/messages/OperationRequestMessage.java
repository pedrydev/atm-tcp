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
public abstract class OperationRequestMessage extends Message {
    private int account;
    private long amount;

    @Override
    public void deserialize(final DataInputStream in) throws IOException {
        this.account = in.readInt();
        this.amount = in.readLong();
    }

    @Override
    public void serialize(final DataOutputStream out) throws IOException {
        out.writeInt(account);
        out.writeLong(amount);
    }
}
