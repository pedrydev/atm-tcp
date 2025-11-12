package dev.pedryv.atm.client.ui;

import dev.pedryv.atm.client.net.TcpClient;
import dev.pedryv.atm.messages.LoginRequestMessage;
import dev.pedryv.atm.messages.LoginResponseMessage;

import java.util.Scanner;

public final class AuthenticationViewImpl implements AuthenticationView {
    private final TcpClient tcpClient;

    public AuthenticationViewImpl(TcpClient tcpClient) {
        this.tcpClient = tcpClient;
    }

    @Override
    public int readAccount() {
        int account = -1;
        String cardNumber;
        String pin;
        final var scanner = new Scanner(System.in);
        while (account == -1) {
            System.out.println("Enter card number");
            cardNumber = scanner.nextLine();
            System.out.println("Enter pin");
            pin = scanner.nextLine();
            final var loginRequest = new LoginRequestMessage(cardNumber, pin);
            final var loginResponse = tcpClient.send(loginRequest);
            if (loginResponse.isEmpty()) {
                System.out.println("Unknown error. Please try again");
                continue;
            }
            if (loginResponse.get() instanceof LoginResponseMessage loginResponseMessage) {
                if (!loginResponseMessage.isSuccess()) {
                    System.out.println("Invalid card number or pin. Please try again");
                    continue;
                }
                account = loginResponseMessage.getAccount();
            }
            else
            {
                System.out.println("There was an error processing the request. Please try again");
            }
        }
        return account;
    }
}
