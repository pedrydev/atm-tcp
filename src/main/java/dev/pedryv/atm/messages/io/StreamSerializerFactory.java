package dev.pedryv.atm.messages.io;

public class StreamSerializerFactory {
    public static StreamSerializer create() {
        final var messageSerializer = MessageSerializerFactory.create();
        final var serializer = new StreamSerializerImpl(messageSerializer);
        return new SignedStreamSerializer(serializer, "SHA-256");
    }
}
