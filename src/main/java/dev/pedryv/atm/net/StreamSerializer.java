package dev.pedryv.atm.net;

import java.io.InputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Optional;

public interface StreamSerializer
{
    Optional<Message> deserialize(final InputStream in) throws IOException;
    void serialize(final OutputStream out, final Message message) throws IOException;
}
