package dev.pedryv.atm.server;

import dev.pedryv.atm.net.MessageSerializer;
import dev.pedryv.atm.net.MessageSerializerImpl;

import java.util.ArrayList;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        final AccountStorage accountStorage = new InMemoryAccountStorage();
        final AuthService authService = new AuthServiceImpl(accountStorage);

        final TransactionStorage transactionStorage = new InMemoryTransactionStorage();
        final AtmService atmService = new AtmServiceImpl(transactionStorage);

        final MessageSerializer serializer = new MessageSerializerImpl();

        final int numberOfServers = 5;
        ArrayList<Thread> threads = new ArrayList<>(numberOfServers);
        IntStream.rangeClosed(1, numberOfServers).forEach(x -> {
            final TcpServer server = new TcpServer(10000 + x, atmService, authService, serializer);
            final Thread thread = new Thread(server);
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
