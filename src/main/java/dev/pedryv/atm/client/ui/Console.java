package dev.pedryv.atm.client.ui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

import static java.lang.StringTemplate.STR;

public final class Console {
    private final AuthenticationView authenticationView;
    private final ArrayList<ConsoleAction> actions;

    public Console(AuthenticationView authenticationView, Collection<? extends ConsoleAction> actions) {
        this.authenticationView = authenticationView;
        this.actions = new ArrayList<>(actions);
    }

    public void show() {
        while (true) {
            final var account = authenticationView.readAccount();
            final var scanner = new Scanner(System.in);
            int input = ' ';
            do {
                System.out.println("Please select an option");
                for (int i=this.actions.size(); i>0; i--) {
                    System.out.println(STR."\{i} - \{this.actions.get(i-1).getName()}");
                }
                System.out.println("0 - Exit");
                input = scanner.nextInt();
                if (input == 0)
                    continue;

                if (input > this.actions.size() || input < 0)
                {
                    System.out.println("Please chosse a valid options\n");
                    continue;
                }
                if (!this.actions.get(input-1).show(account))
                    System.out.println("There was an unexpected problem");
                System.out.println();
            } while (input != 0);

        }
    }
}
