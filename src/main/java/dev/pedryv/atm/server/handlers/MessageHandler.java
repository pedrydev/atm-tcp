package dev.pedryv.atm.server.handlers;

import dev.pedryv.atm.messages.Message;

public interface MessageHandler {
    MessageHandlingResult handle(Message message);
}
