package dev.pedryv.atm.server;

import dev.pedryv.atm.net.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Optional;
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
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            logger.info("Ready to accept connection on port: " + port);
            while (!serverSocket.isClosed())
            {
                try (Socket socket = serverSocket.accept()) {
                    logger.info("New connection on port: " + port);
                    final InputStream in = socket.getInputStream();
                    final OutputStream out = socket.getOutputStream();
                    final byte[] inBytes = in.readAllBytes();
                    Optional<Message> inputMessage = messageSerializer.deserialize(inBytes);
                    if (inputMessage.isEmpty()) {
                        ResponseMessage responseMessage = new ResponseMessage(false);
                        final byte[] outBytes = messageSerializer.serialize(responseMessage);
                        out.write(outBytes);
                    } else {
                        Message outputMessage = process(inputMessage.get());
                        final byte[] outBytes2 = messageSerializer.serialize(outputMessage);
                        out.write(outBytes2);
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
            final Optional<Integer> account = authService.login(
                loginRequestMessage.getCardNumber(),
                loginRequestMessage.getPin());
            return account
                .map(LoginResponseMessage::new)
                .orElseGet(LoginResponseMessage::new);
        }
        if (message instanceof DepositMessage depositMessage) {
            atmService.deposit(
                depositMessage.getAccount(),
                depositMessage.getAmount());
            return new ResponseMessage(true);
        }
        if (message instanceof WithdrawMessage withdrawMessage) {
            final boolean success = atmService.withdraw(
                withdrawMessage.getAccount(),
                withdrawMessage.getAmount());
            return new ResponseMessage(success);
        }
        if (message instanceof BalanceRequestMessage balanceRequestMessage) {
            final long balance = atmService.getBalance(balanceRequestMessage.getAccount());
            return new BalanceResponseMessage(balance);
        }
        return new ResponseMessage(false);
    }
}
