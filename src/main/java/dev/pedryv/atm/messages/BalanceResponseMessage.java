package dev.pedryv.atm.messages;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

@Getter
@NoArgsConstructor
public final class BalanceResponseMessage extends ResponseMessage {
    private long amount = 0;

    public BalanceResponseMessage(long amount) {
        super(true);
        this.amount = amount;
    }

    @Override
    public void deserialize(final DataInputStream in) throws IOException {
        super.deserialize(in);
        this.amount = in.readLong();
    }

    @Override
    public void serialize(final DataOutputStream out) throws IOException {
        super.serialize(out);
        out.writeLong(amount);
    }
}
