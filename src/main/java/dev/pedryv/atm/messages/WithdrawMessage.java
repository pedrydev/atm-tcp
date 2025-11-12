package dev.pedryv.atm.messages;

public final class WithdrawMessage extends OperationRequestMessage {
    public WithdrawMessage() {}

    public WithdrawMessage(int account, long amount) { super(account, amount); }
}
