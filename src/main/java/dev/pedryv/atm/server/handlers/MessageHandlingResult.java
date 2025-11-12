package dev.pedryv.atm.server.handlers;

import dev.pedryv.atm.messages.Message;

import java.util.Optional;

public record MessageHandlingResult(boolean handled, Optional<Message> message) { }
