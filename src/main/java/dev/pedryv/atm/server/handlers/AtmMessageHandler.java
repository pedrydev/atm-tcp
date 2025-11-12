package dev.pedryv.atm.server.handlers;

import dev.pedryv.atm.messages.*;
import dev.pedryv.atm.server.services.AtmService;

import java.util.Optional;

public final class AtmMessageHandler implements MessageHandler {
    private final AtmService atmService;

    public AtmMessageHandler(AtmService atmService) {
        this.atmService = atmService;
    }

    @Override
    public MessageHandlingResult handle(Message message) {
        if (message instanceof DepositMessage depositMessage) {
            atmService.deposit(
                    depositMessage.getAccount(),
                    depositMessage.getAmount());
            return new MessageHandlingResult(true, Optional.of(new ResponseMessage(true)));
        }
        if (message instanceof WithdrawMessage withdrawMessage) {
            final var success = atmService.withdraw(
                    withdrawMessage.getAccount(),
                    withdrawMessage.getAmount());
            return new MessageHandlingResult(true, Optional.of(new ResponseMessage(success)));
        }
        if (message instanceof BalanceRequestMessage balanceRequestMessage) {
            final var balance = atmService.getBalance(balanceRequestMessage.getAccount());
            return new MessageHandlingResult(true, Optional.of(new BalanceResponseMessage(balance)));
        }
        return new MessageHandlingResult(false, Optional.empty());
    }
}
