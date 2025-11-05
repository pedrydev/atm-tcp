package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public abstract class Message {
    public Message() {}
    public Message(ObjectInputStream stream) {};

    public abstract void serialize(ObjectOutputStream stream) throws IOException;
}
