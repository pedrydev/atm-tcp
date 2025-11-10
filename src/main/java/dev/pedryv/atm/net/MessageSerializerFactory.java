package dev.pedryv.atm.net;

public class MessageSerializerFactory {
    public static StreamSerializer create() {
        final var serializer = new StreamSerializerImpl();
        serializer.register(LoginRequestMessage.class, MessageType.LoginRequest);
        serializer.register(LoginResponseMessage.class, MessageType.LoginResponse);
        serializer.register(DepositMessage.class, MessageType.Deposit);
        serializer.register(WithdrawMessage.class, MessageType.Withdraw);
        serializer.register(BalanceRequestMessage.class, MessageType.BalanceRequest);
        serializer.register(BalanceResponseMessage.class, MessageType.BalanceResponse);
        serializer.register(ResponseMessage.class, MessageType.ResponseMessage);
        return new SignedStreamSerializer(serializer, "SHA-256");
    }
}
