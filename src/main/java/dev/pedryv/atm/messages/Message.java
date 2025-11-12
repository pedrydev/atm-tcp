package dev.pedryv.atm.messages;

import java.io.*;

public abstract class Message implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    public abstract MessageType messageType();
}
