package dev.pedryv.atm.messages;

import java.io.*;

public abstract class Message implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    public abstract void deserialize(final DataInputStream in) throws IOException;
    public abstract void serialize(final DataOutputStream out) throws IOException;
}
