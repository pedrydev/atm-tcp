package dev.pedryv.atm.server;

import dev.pedryv.atm.net.*;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public final class TcpServer implements Runnable {
    private final Logger logger = Logger.getLogger(TcpServer.class.getSimpleName());
    private final int port;
    private final AtmService atmService;
    private final AuthService authService;
    private final StreamSerializer streamSerializer;

    public TcpServer(
        int port,
        AtmService atmService,
        AuthService authService,
        StreamSerializer streamSerializer
    ) {
        this.port = port;
        this.atmService = atmService;
        this.authService = authService;
        this.streamSerializer = streamSerializer;
    }

    @Override
    public void run() {
        try (final var serverSocket = new ServerSocket(port)) {
            logger.info("Ready to accept connection on port: " + port);
            while (!serverSocket.isClosed())
            {
                try (final var socket = serverSocket.accept();
                     final var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                    executor.submit(() -> {
                        try {
                            final var in = socket.getInputStream();
                            final var out = socket.getOutputStream();
                            final var inputMessage = streamSerializer.deserialize(in);
                            if (inputMessage.isEmpty()) {
                                final var responseMessage = new ResponseMessage(false);
                                streamSerializer.serialize(out, responseMessage);
                            } else {
                                final var outputMessage = process(inputMessage.get());
                                streamSerializer.serialize(out, outputMessage);
                            }
                            out.flush();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Message process(Message message) {
        if (message instanceof LoginRequestMessage loginRequestMessage) {
            final var account = authService.login(
                loginRequestMessage.getCardNumber(),
                loginRequestMessage.getPin());
            return account
                .map(x -> new LoginResponseMessage(x, true))
                .orElseGet(LoginResponseMessage::new);
        }
        if (message instanceof DepositMessage depositMessage) {
            atmService.deposit(
                depositMessage.getAccount(),
                depositMessage.getAmount());
            return new ResponseMessage(true);
        }
        if (message instanceof WithdrawMessage withdrawMessage) {
            final var success = atmService.withdraw(
                withdrawMessage.getAccount(),
                withdrawMessage.getAmount());
            return new ResponseMessage(success);
        }
        if (message instanceof BalanceRequestMessage balanceRequestMessage) {
            final var balance = atmService.getBalance(balanceRequestMessage.getAccount());
            return new BalanceResponseMessage(balance);
        }
        return new ResponseMessage(false);
    }
}
