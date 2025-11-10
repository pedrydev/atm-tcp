package dev.pedryv.atm.net;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

@Getter
@NoArgsConstructor
public final class LoginResponseMessage extends ResponseMessage {
    private int account;

    public LoginResponseMessage(int account, boolean success) {
        super(success);
        this.account = account;
    }

    @Override
    public void deserialize(DataInputStream in) throws IOException {
        super.deserialize(in);
        this.account = in.readInt();
    }

    @Override
    public void serialize(DataOutputStream out) throws IOException {
        super.serialize(out);
        out.writeInt(account);
    }
}
