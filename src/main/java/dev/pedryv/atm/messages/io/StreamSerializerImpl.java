package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.messages.MessageType;
import lombok.AllArgsConstructor;

import java.io.*;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

@AllArgsConstructor
final class StreamSerializerImpl implements StreamSerializer {
    private final Logger logger = Logger.getLogger(StreamSerializerImpl.class.getSimpleName());
    private final MessageSerializer messageSerializer;
    private final int VERSION = 1;

    @Override
    public Optional<Message> deserialize(final InputStream in) throws IOException {
        final var inData = new DataInputStream(in);
        final var version = inData.readInt();
        if (version != VERSION) {
            logger.warning(STR."Unsupported message version: \{version}");
            return Optional.empty();
        }

        final int type = inData.readInt();
        final var messageType = MessageType.values()[type];
        final var message = this.messageSerializer.deserialize(inData, messageType);
        if (message.isEmpty())
            logger.log(Level.SEVERE, STR."Unsupported message type: \{messageType.name()}");
        return message;
    }

    @Override
    public void serialize(final OutputStream out, final Message message) throws IOException {
        if (this.messageSerializer.canSerialize(message)) {
            final var outData = new DataOutputStream(out);
            outData.writeInt(VERSION);
            outData.writeInt(message.messageType().ordinal());
            this.messageSerializer.serialize(outData, message);
            return;
        }
        throw new IllegalArgumentException(STR."Unsupported message type: \{message.messageType()}");
    }
}
