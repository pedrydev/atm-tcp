package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.messages.MessageType;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Optional;

interface MessageSerializer {
    boolean canSerialize(final Message message);
    Optional<Message> deserialize(final DataInputStream in, final MessageType messageType) throws IOException;
    void serialize(final DataOutputStream out, final Message message) throws IOException;
}
