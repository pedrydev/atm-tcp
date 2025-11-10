package dev.pedryv.atm.net;

import java.io.*;
import java.util.Optional;
import java.util.logging.Logger;

public final class MessageSerializerImpl implements MessageSerializer {
    private final Logger logger = Logger.getLogger(MessageSerializerImpl.class.getSimpleName());

    @Override
    public Optional<Message> deserialize(final DataInputStream in) throws IOException {
        final var version = in.readInt();
        if (version != 1) {
            logger.warning("Unsupported message version: " + version);
            return Optional.empty();
        }

        final int type = in.readInt();
        final var messageType = MessageType.values()[type];
        final Message message = switch (messageType) {
            case LoginRequest -> new LoginRequestMessage();
            case LoginResponse -> new LoginResponseMessage();
            case Deposit -> new DepositMessage();
            case Withdraw -> new WithdrawMessage();
            case BalanceRequest -> new BalanceRequestMessage();
            case BalanceResponse -> new BalanceResponseMessage();
            case ResponseMessage -> new ResponseMessage();
        };
        message.deserialize(in);
        return Optional.of(message);
    }

    @Override
    public void serialize(DataOutputStream out, Message message) throws IOException {
        final var type = getMessageType(message);
        out.writeInt(1);
        out.writeInt(type.ordinal());
        message.serialize(out);
    }

    private static MessageType getMessageType(Message message) {
        if (message instanceof LoginRequestMessage)
            return MessageType.LoginRequest;
        if (message instanceof LoginResponseMessage)
            return MessageType.LoginResponse;
        if (message instanceof DepositMessage)
            return MessageType.Deposit;
        if (message instanceof WithdrawMessage)
            return MessageType.Withdraw;
        if (message instanceof BalanceRequestMessage)
            return MessageType.BalanceRequest;
        if (message instanceof BalanceResponseMessage)
            return MessageType.BalanceResponse;
        if (message instanceof ResponseMessage)
            return MessageType.ResponseMessage;
        throw new IllegalArgumentException("Message not supported");
    }
}
