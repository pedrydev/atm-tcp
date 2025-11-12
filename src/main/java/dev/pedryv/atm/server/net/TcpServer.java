package dev.pedryv.atm.server.net;

import dev.pedryv.atm.messages.*;
import dev.pedryv.atm.messages.io.StreamSerializer;
import dev.pedryv.atm.server.handlers.MessageHandler;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public final class TcpServer implements Runnable {
    private final Logger logger = Logger.getLogger(TcpServer.class.getSimpleName());
    private final int port;
    private final StreamSerializer streamSerializer;
    private final ArrayList<MessageHandler> messageHandlers = new ArrayList<>();

    public TcpServer(int port, StreamSerializer streamSerializer) {
        this.port = port;
        this.streamSerializer = streamSerializer;
    }

    public void registerHandler(final MessageHandler messageHandler) {
        this.messageHandlers.add(messageHandler);
    }

    @Override
    public void run() {
        try (final var serverSocket = new ServerSocket(port)) {
            logger.info(STR."Ready to accept connection on port: \{port}");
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
        for (MessageHandler handler : messageHandlers) {
            final var result = handler.handle(message);
            if (result.handled())
                return result.message().orElse(new ResponseMessage(false));
        }
        logger.info(STR."Message not processed: \{message.getClass().getSimpleName()}");
        return new ResponseMessage(false);
    }
}
