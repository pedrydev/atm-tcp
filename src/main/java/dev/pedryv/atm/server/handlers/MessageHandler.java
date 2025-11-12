package dev.pedryv.atm.server.handlers;

import dev.pedryv.atm.net.Message;

public interface MessageHandler {
    MessageHandlingResult handle(Message message);
}
