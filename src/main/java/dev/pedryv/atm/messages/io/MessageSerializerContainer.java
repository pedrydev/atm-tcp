package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.messages.MessageType;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

final class MessageSerializerContainer implements MessageSerializer {
    private final ArrayList<MessageSerializer> serializers;

    public MessageSerializerContainer(final Collection<MessageSerializer> serializers) {
        this.serializers = new ArrayList<>(serializers);
    }

    @Override
    public boolean canSerialize(final Message message) {
        return serializers.stream().anyMatch(x -> x.canSerialize(message));
    }

    @Override
    public Optional<Message> deserialize(final DataInputStream in, final MessageType messageType) throws IOException {
        for (final var serializer : this.serializers) {
            final var message = serializer.deserialize(in, messageType);
            if (message.isPresent())
                return message;
        }
        return Optional.empty();
    }

    @Override
    public void serialize(final DataOutputStream out, final Message message) throws IOException {
        final var serializer = this.serializers.stream()
            .filter(x -> x.canSerialize(message))
            .findAny();
        if (serializer.isPresent())
            serializer.get().serialize(out, message);
    }
}
