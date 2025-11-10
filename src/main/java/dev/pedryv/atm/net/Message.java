package dev.pedryv.atm.net;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public abstract class Message {
    public abstract void deserialize(final DataInputStream in) throws IOException;
    public abstract void serialize(final DataOutputStream out) throws IOException;
}
