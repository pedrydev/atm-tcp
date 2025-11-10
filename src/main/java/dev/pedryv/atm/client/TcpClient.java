package dev.pedryv.atm.client;

import dev.pedryv.atm.net.Message;
import dev.pedryv.atm.net.MessageSerializer;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class TcpClient {
    private final Logger logger = Logger.getLogger(TcpClient.class.getSimpleName());
    private final MessageSerializer serializer;
    private final String host;
    private final int[] ports;

    public TcpClient(MessageSerializer serializer, String host, int[] ports) {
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
                final var out = new DataOutputStream(socket.getOutputStream());
                serializer.serialize(out, message);
                out.flush();
                final var in = new DataInputStream(socket.getInputStream());
                return serializer.deserialize(in);
            }
        }
        catch (Exception e) {
            logger.log(Level.SEVERE, e.getMessage());
            return Optional.empty();
        }
    }

    private Optional<Socket> connect() {
        for (final int port : ports) {
            try {
                final var socket = new Socket(this.host, port);
                logger.info("Connection established to port " + port);
                return Optional.of(socket);
            } catch (Exception e) {
                logger.log(Level.WARNING, e.getMessage());
            }
        }
        return Optional.empty();
    }
}
