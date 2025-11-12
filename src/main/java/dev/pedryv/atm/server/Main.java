package dev.pedryv.atm.server;

import dev.pedryv.atm.messages.io.StreamSerializerFactory;
import dev.pedryv.atm.server.handlers.AtmMessageHandler;
import dev.pedryv.atm.server.handlers.AuthMessageHandler;
import dev.pedryv.atm.server.net.TcpServer;
import dev.pedryv.atm.server.persistence.InMemoryAccountStorage;
import dev.pedryv.atm.server.persistence.InMemoryTransactionStorage;
import dev.pedryv.atm.server.services.AtmServiceImpl;
import dev.pedryv.atm.server.services.AuthServiceImpl;

import java.util.ArrayList;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        final var accountStorage = new InMemoryAccountStorage();
        final var authService = new AuthServiceImpl(accountStorage);
        final var authHandler = new AuthMessageHandler(authService);

        final var transactionStorage = new InMemoryTransactionStorage();
        final var atmService = new AtmServiceImpl(transactionStorage);
        final var atmHandler = new AtmMessageHandler(atmService);

        final var serializer = StreamSerializerFactory.create();

        final var numberOfServers = 5;
        final var threads = new ArrayList<Thread>(numberOfServers);
        IntStream.rangeClosed(1, numberOfServers).forEach(x -> {
            final var server = new TcpServer(10000 + x, serializer);
            server.registerHandler(authHandler);
            server.registerHandler(atmHandler);
            final var thread = new Thread(server);
            threads.add(thread);
            thread.start();
        });
        threads.forEach(x -> {
            try {
                x.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
