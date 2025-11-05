package dev.pedryv.atm.net;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Optional;

public interface MessageSerializer
{
    Optional<Message> deserialize(InputStream stream) throws IOException;
    void serialize(OutputStream stream, Message message) throws IOException;
}
