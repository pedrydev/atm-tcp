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
public class ResponseMessage extends Message {
    protected boolean success;

    @Override
    public void deserialize(final DataInputStream in) throws IOException {
        this.success = in.readBoolean();
    }

    @Override
    public void serialize(final DataOutputStream out) throws IOException {
        out.writeBoolean(success);
    }
}
