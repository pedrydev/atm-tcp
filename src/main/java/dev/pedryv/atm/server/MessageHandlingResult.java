package dev.pedryv.atm.server;

import dev.pedryv.atm.net.Message;

import java.util.Optional;

public record MessageHandlingResult(boolean handled, Optional<Message> message) { }
