package dev.pedryv.atm.client.ui;

import dev.pedryv.atm.client.net.TcpClient;
import dev.pedryv.atm.messages.BalanceRequestMessage;
import dev.pedryv.atm.messages.BalanceResponseMessage;

public final class CheckBalanceAction implements ConsoleAction {
    private final TcpClient tcpClient;

    public CheckBalanceAction(TcpClient tcpClient) {
        this.tcpClient = tcpClient;
    }

    @Override
    public String getName() {
        return "Check balance";
    }

    @Override
    public boolean show(final int account) {
        final var request = new BalanceRequestMessage(account);
        final var response = tcpClient.send(request);
        if (response.isEmpty())
            return false;

        if (response.get() instanceof BalanceResponseMessage balanceResponseMessage &&
            balanceResponseMessage.isSuccess())
        {
            System.out.println(STR."Current balance: \{balanceResponseMessage.getAmount()}");
            return true;
        }
        return false;
    }
}
