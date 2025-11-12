package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.messages.MessageType;

import java.io.*;
import java.util.HashMap;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class StreamSerializerImpl implements StreamSerializer {
    private final Logger logger = Logger.getLogger(StreamSerializerImpl.class.getSimpleName());
    private final HashMap<Class<? extends Message>, MessageType> supportedMessages = new HashMap<>();
    private final HashMap<MessageType, Class<? extends Message>> supportedMessageTypes = new HashMap<>();

    public void register(Class<? extends Message> cls, MessageType messageType) {
        supportedMessages.put(cls, messageType);
        supportedMessageTypes.put(messageType, cls);
    }

    @Override
    public Optional<Message> deserialize(final InputStream in) throws IOException {
        final var inData = new DataInputStream(in);
        final var version = inData.readInt();
        if (version != 1) {
            logger.warning("Unsupported message version: " + version);
            return Optional.empty();
        }

        final int type = inData.readInt();
        final var messageType = MessageType.values()[type];
        if (supportedMessageTypes.containsKey(messageType)) {
            final var cls = supportedMessageTypes.get(messageType);
            try {
                final var message = cls.getDeclaredConstructor().newInstance();
                message.deserialize(inData);
                return Optional.of(message);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        logger.log(Level.SEVERE, "Unsupported message type: " + messageType.name());
        return Optional.empty();
    }

    @Override
    public void serialize(final OutputStream out, final Message message) throws IOException {
        final var cls = message.getClass();
        if (supportedMessages.containsKey(cls)) {
            final var messageType = supportedMessages.get(cls);
            final var outData = new DataOutputStream(out);
            outData.writeInt(1);
            outData.writeInt(messageType.ordinal());
            message.serialize(outData);
            return;
        }
        throw new IllegalArgumentException("Unsupported message type: " + cls.getSimpleName());
    }
}
