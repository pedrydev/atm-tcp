package dev.pedryv.atm.server;

import dev.pedryv.atm.net.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.logging.Logger;

public final class TcpServer implements Runnable {
    private final Logger logger = Logger.getLogger(TcpServer.class.getSimpleName());
    private final int port;
    private final AtmService atmService;
    private final AuthService authService;
    private final MessageSerializer messageSerializer;

    public TcpServer(
        int port,
        AtmService atmService,
        AuthService authService,
        MessageSerializer messageSerializer
    ) {
        this.port = port;
        this.atmService = atmService;
        this.authService = authService;
        this.messageSerializer = messageSerializer;
    }

    @Override
    public void run() {
        try (final var serverSocket = new ServerSocket(port)) {
            logger.info("Ready to accept connection on port: " + port);
            while (!serverSocket.isClosed())
            {
                try (final var socket = serverSocket.accept()) {
                    final var in = new DataInputStream(socket.getInputStream());
                    final var out = new DataOutputStream(socket.getOutputStream());
                    final var inputMessage = messageSerializer.deserialize(in);
                    if (inputMessage.isEmpty()) {
                        final var responseMessage = new ResponseMessage(false);
                        messageSerializer.serialize(out, responseMessage);
                    } else {
                        final var outputMessage = process(inputMessage.get());
                        messageSerializer.serialize(out, outputMessage);
                    }
                    out.flush();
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
