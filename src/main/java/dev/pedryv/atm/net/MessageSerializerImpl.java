package dev.pedryv.atm.net;

import java.io.*;
import java.util.HashMap;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class MessageSerializerImpl implements MessageSerializer {
    private final Logger logger = Logger.getLogger(MessageSerializerImpl.class.getSimpleName());
    private final HashMap<Class<? extends Message>, MessageType> supportedMessages = new HashMap<>();
    private final HashMap<MessageType, Class<? extends Message>> supportedMessageTypes = new HashMap<>();

    public void register(Class<? extends Message> cls, MessageType messageType) {
        supportedMessages.put(cls, messageType);
        supportedMessageTypes.put(messageType, cls);
    }

    @Override
    public Optional<Message> deserialize(final DataInputStream in) throws IOException {
        final var version = in.readInt();
        if (version != 1) {
            logger.warning("Unsupported message version: " + version);
            return Optional.empty();
        }

        final int type = in.readInt();
        final var messageType = MessageType.values()[type];
        if (supportedMessageTypes.containsKey(messageType)) {
            final var cls = supportedMessageTypes.get(messageType);
            try {
                final var message = cls.getDeclaredConstructor().newInstance();
                message.deserialize(in);
                return Optional.of(message);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        logger.log(Level.SEVERE, "Unsupported message type: " + messageType.name());
        return Optional.empty();
    }

    @Override
    public void serialize(DataOutputStream out, Message message) throws IOException {
        final var cls = message.getClass();
        if (supportedMessages.containsKey(cls)) {
            final var messageType = supportedMessages.get(cls);
            out.writeInt(1);
            out.writeInt(messageType.ordinal());
            message.serialize(out);
            return;
        }
        throw new IllegalArgumentException("Unsupported message type: " + cls.getSimpleName());
    }
}
