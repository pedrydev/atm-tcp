package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.LoginRequestMessage;
import dev.pedryv.atm.messages.LoginResponseMessage;
import dev.pedryv.atm.messages.Message;
import dev.pedryv.atm.messages.MessageType;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

final class AuthMessageSerializer implements MessageSerializer {
    private final List<MessageType> supportedTypes = List.of(MessageType.LoginRequest, MessageType.LoginResponse);

    @Override
    public boolean canSerialize(Message message) {
        return supportedTypes.contains(message.messageType());
    }

    @Override
    public Optional<Message> deserialize(final DataInputStream in, final MessageType messageType) throws IOException {
        return switch (messageType) {
            case LoginRequest -> Optional.of(new LoginRequestMessage(in.readUTF(), in.readUTF()));
            case LoginResponse -> Optional.of(new LoginResponseMessage(in.readBoolean(), in.readInt()));
            default -> Optional.empty();
        };
    }

    @Override
    public void serialize(DataOutputStream out, Message message) throws IOException {
        if (message instanceof LoginRequestMessage loginRequestMessage) {
            out.writeUTF(loginRequestMessage.getCardNumber());
            out.writeUTF(loginRequestMessage.getPin());
        } else if (message instanceof LoginResponseMessage loginResponseMessage) {
            out.writeBoolean(loginResponseMessage.isSuccess());
            out.writeInt(loginResponseMessage.getAccount());
        }
    }
}
