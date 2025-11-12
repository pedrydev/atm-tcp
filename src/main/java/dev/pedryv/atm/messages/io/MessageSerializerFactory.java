package dev.pedryv.atm.messages.io;

import java.util.List;

final class MessageSerializerFactory {
    public static MessageSerializer create() {
        final var serializers = List.of(new AuthMessageSerializer(), new AtmMessageSerializer());
        return new MessageSerializerContainer(serializers);
    }
}
