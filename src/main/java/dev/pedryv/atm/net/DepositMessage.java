package dev.pedryv.atm.net;

public final class DepositMessage extends OperationRequestMessage {
    public DepositMessage() {}

    public DepositMessage(int account, long amount) { super(account, amount); }
}
