package dev.pedryv.atm.client.net;

import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.messages.io.StreamSerializer;

import java.net.Socket;
import java.util.Optional;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class TcpClient {
    private final Logger logger = Logger.getLogger(TcpClient.class.getSimpleName());
    private final Random random = new Random();
    private final StreamSerializer serializer;
    private final String host;
    private final int[] ports;

    public TcpClient(StreamSerializer serializer, String host, int[] ports) {
        this.serializer = serializer;
        this.host = host;
        this.ports = ports;
    }

    public Optional<Message> send(Message message) {
        final var connectionResult = connect();
        if (connectionResult.isEmpty())
            return Optional.empty();

        try {
            try (final var socket = connectionResult.get()) {
                serializer.serialize(socket.getOutputStream(), message);
                socket.getOutputStream().flush();
                return serializer.deserialize(socket.getInputStream());
            }
        }
        catch (Exception e) {
            logger.log(Level.SEVERE, e.getMessage());
            return Optional.empty();
        }
    }

    private Optional<Socket> connect() {
        final var maxAttempts = 10;
        int attempts = 0;
        do {
            final var port = ports[random.nextInt(0, ports.length)];
            try {
                final var socket = new Socket(this.host, port);
                logger.info(STR."Connection established to port \{port}");
                return Optional.of(socket);
            } catch (Exception e) {
                logger.log(Level.WARNING, e.getMessage());
            }
            attempts++;
        } while (attempts < maxAttempts);
        return Optional.empty();
    }
}
