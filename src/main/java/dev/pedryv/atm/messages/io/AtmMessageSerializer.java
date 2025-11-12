package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

final class AtmMessageSerializer implements MessageSerializer {
    private final List<MessageType> supportedTypes = List.of(
            MessageType.BalanceRequest,
            MessageType.ResponseMessage,
            MessageType.Withdraw,
            MessageType.Deposit,
            MessageType.BalanceResponse);

    @Override
    public boolean canSerialize(Message message) {
        return supportedTypes.contains(message.messageType());
    }

    public Optional<Message> deserialize(DataInputStream in, MessageType messageType) throws IOException {
        return switch (messageType) {
            case BalanceRequest -> Optional.of(new BalanceRequestMessage(in.readInt()));
            case BalanceResponse -> Optional.of(new BalanceResponseMessage(in.readLong()));
            case Deposit -> Optional.of(new DepositMessage(in.readInt(), in.readLong()));
            case Withdraw -> Optional.of(new WithdrawMessage(in.readInt(), in.readLong()));
            case ResponseMessage -> Optional.of(new ResponseMessage(in.readBoolean()));
            default -> Optional.empty();
        };
    }

    @Override
    public void serialize(DataOutputStream out, Message message) throws IOException {
        if (message instanceof BalanceRequestMessage balanceRequestMessage) {
            out.writeInt(balanceRequestMessage.getAccount());
        } else if (message instanceof BalanceResponseMessage balanceResponseMessage) {
            out.writeLong(balanceResponseMessage.getAmount());
        } else if (message instanceof DepositMessage depositMessage) {
            out.writeInt(depositMessage.getAccount());
            out.writeLong(depositMessage.getAmount());
        } else if (message instanceof WithdrawMessage withdrawMessage) {
            out.writeInt(withdrawMessage.getAccount());
            out.writeLong(withdrawMessage.getAmount());
        } else if (message instanceof ResponseMessage responseMessage) {
            out.writeBoolean(responseMessage.isSuccess());
        }
    }
}
