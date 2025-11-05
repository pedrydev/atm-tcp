package dev.pedryv.atm.net;

import java.io.*;
import java.util.Optional;
import java.util.logging.Logger;

public final class MessageSerializerImpl implements MessageSerializer {
    private final Logger logger = Logger.getLogger(MessageSerializerImpl.class.getSimpleName());

    public Optional<Message> deserialize(byte[] bytes) throws IOException {
        final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        final ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        final int version = objectInputStream.readInt();
        if (version != 1) {
            logger.warning("Unsupported message version: " + version);
            return Optional.empty();
        }
        final int type = objectInputStream.readInt();
        final MessageType messageType = MessageType.values()[type];
        return switch (messageType) {
            case LoginRequest -> Optional.of(new LoginRequestMessage(objectInputStream));
            case LoginResponse -> Optional.of(new LoginResponseMessage(objectInputStream));
            case Deposit -> Optional.of(new DepositMessage(objectInputStream));
            case Withdraw -> Optional.of(new WithdrawMessage(objectInputStream));
            case BalanceRequest -> Optional.of(new BalanceRequestMessage(objectInputStream));
            case BalanceResponse -> Optional.of(new BalanceResponseMessage(objectInputStream));
            case ResponseMessage -> Optional.of(new ResponseMessage(objectInputStream));
        };
    }

    public byte[] serialize(Message message) throws IOException {
        final MessageType type = getMessageType(message);
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeInt(1);
        objectOutputStream.writeInt(type.ordinal());
        message.serialize(objectOutputStream);
        return byteArrayOutputStream.toByteArray();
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
