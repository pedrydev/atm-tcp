package dev.pedryv.atm.messages;

public final class DepositMessage extends OperationRequestMessage {
    public DepositMessage() {}

    public DepositMessage(int account, long amount) { super(account, amount); }
}
