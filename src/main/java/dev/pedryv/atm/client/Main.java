package dev.pedryv.atm.client;

import dev.pedryv.atm.client.net.TcpClient;
import dev.pedryv.atm.client.ui.AtmConsole;
import dev.pedryv.atm.client.ui.AuthenticationViewImpl;
import dev.pedryv.atm.messages.io.StreamSerializerFactory;

import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        final var serializer = StreamSerializerFactory.create();
        final var ports = IntStream.rangeClosed(10000, 10005).toArray();
        final var tcpClient = new TcpClient(serializer, "localhost", ports);

        final var authenticationView = new AuthenticationViewImpl(tcpClient);
        final var console = new AtmConsole(authenticationView);
        console.run();
    }
}
