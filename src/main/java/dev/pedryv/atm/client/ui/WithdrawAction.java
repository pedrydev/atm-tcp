package dev.pedryv.atm.client.ui;

import dev.pedryv.atm.client.net.TcpClient;
import dev.pedryv.atm.messages.DepositMessage;
import dev.pedryv.atm.messages.ResponseMessage;
import dev.pedryv.atm.messages.WithdrawMessage;
import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public final class WithdrawAction implements ConsoleAction {
    private final TcpClient tcpClient;

    @Override
    public String getName() {
        return "Withdraw";
    }

    @Override
    public boolean show(final int account) {
        final var scanner = new Scanner(System.in);
        long amount ;
        do {
            System.out.println("Specify the amount or press 0 to return");
            amount = scanner.nextLong();
            if (amount < 0)
            {
                System.out.println("Please enter a valid amount");
                continue;
            }
            if (amount == 0)
                return true;
        } while (amount < 0);
        final var request = new WithdrawMessage(account, amount);
        final var response = tcpClient.send(request);
        if (response.isPresent() &&
            response.get() instanceof ResponseMessage responseMessage &&
            responseMessage.isSuccess()) {
            System.out.println("Deposit completed");
            return true;
        }
        return false;
    }
}
