package dev.pedryv.atm.client;

import dev.pedryv.atm.client.net.TcpClient;
import dev.pedryv.atm.client.ui.CheckBalanceAction;
import dev.pedryv.atm.client.ui.Console;
import dev.pedryv.atm.client.ui.AuthenticationViewImpl;
import dev.pedryv.atm.client.ui.ConsoleAction;
import dev.pedryv.atm.messages.io.StreamSerializerFactory;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        final var serializer = StreamSerializerFactory.create();
        final var ports = IntStream.rangeClosed(10001, 10005).toArray();
        final var tcpClient = new TcpClient(serializer, "localhost", ports);

        final var authenticationView = new AuthenticationViewImpl(tcpClient);
        final Collection<? extends ConsoleAction> consoleActions = Arrays.asList(
            new CheckBalanceAction(tcpClient)
        );
        final var console = new Console(authenticationView, consoleActions);
        console.show();
    }
}
