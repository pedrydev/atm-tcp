package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ResponseMessage extends Message {
    boolean success;

    public ResponseMessage(ObjectInputStream stream) throws IOException {
        super(stream);
        success = stream.readBoolean();
    }

    @Override
    public void serialize(ObjectOutputStream stream) throws IOException {
        stream.writeBoolean(success);
    }
}
