package dev.pedryv.atm.client;

import dev.pedryv.atm.net.*;

import java.io.IOException;
import java.util.Optional;
import java.util.Scanner;

public final class AtmConsole {
    private final MessageSerializer serializer;
    private final TcpClient client;
    private int account = -1;

    public AtmConsole(MessageSerializer serializer, TcpClient client) {
        this.serializer = serializer;
        this.client = client;
    }

    public void run() {
        String cardNumber;
        String pin;
        Scanner scanner = new Scanner(System.in);
        while (account == -1) {
            System.out.println("Enter card number");
            cardNumber = scanner.nextLine();
            System.out.println("Enter pin");
            pin = scanner.nextLine();
            LoginRequestMessage loginRequest = new LoginRequestMessage(cardNumber, pin);
            try {
                client.connect();
                final byte[] outBytes = serializer.serialize(loginRequest);
                client.getOutStream().write(outBytes);
                client.getOutStream().flush();
                final byte[] inBytes = client.getInputStream().readAllBytes();
                Optional<Message> loginResponse = serializer.deserialize(inBytes);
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
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(account);
    }
}
