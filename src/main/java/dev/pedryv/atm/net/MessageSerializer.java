package dev.pedryv.atm.net;

import java.io.*;
import java.util.Optional;

public interface MessageSerializer
{
    Optional<Message> deserialize(final DataInputStream in) throws IOException;
    void serialize(final DataOutputStream out, final Message message) throws IOException;
}
