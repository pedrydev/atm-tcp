package dev.pedryv.atm.server;

import dev.pedryv.atm.net.MessageSerializer;
import dev.pedryv.atm.net.MessageSerializerImpl;

public class Main {
    public static void main(String[] args) {
        final AccountStorage accountStorage = new InMemoryAccountStorage();
        final AuthService authService = new AuthServiceImpl(accountStorage);

        final TransactionStorage transactionStorage = new InMemoryTransactionStorage();
        final AtmService atmService = new AtmServiceImpl(transactionStorage);

        final MessageSerializer serializer = new MessageSerializerImpl();

        final TcpServer server = new TcpServer(10000, atmService, authService, serializer);
        server.run();
    }
}
