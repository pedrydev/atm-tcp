package dev.pedryv.atm.client.ui;

import dev.pedryv.atm.client.net.TcpClient;
import dev.pedryv.atm.messages.*;

import java.util.Scanner;

public final class AtmConsole {
    private final AuthenticationView authenticationView;

    public AtmConsole(AuthenticationView authenticationView) {
        this.authenticationView = authenticationView;
    }

    public void run() {
        while (true) {
            final var account = authenticationView.readAccount();
            System.out.println(account);
        }
    }
}
