package dev.pedryv.atm.server;

import dev.pedryv.atm.net.Message;

public interface MessageHandler {
    MessageHandlingResult handle(Message message);
}
