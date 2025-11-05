package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Optional;

public interface MessageSerializer
{
    Optional<Message> deserialize(byte[] bytes) throws IOException;
    byte[] serialize(Message message) throws IOException;
}
