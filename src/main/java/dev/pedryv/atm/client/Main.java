package dev.pedryv.atm.client;

import dev.pedryv.atm.net.MessageSerializer;
import dev.pedryv.atm.net.MessageSerializerImpl;

import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        final MessageSerializer serializer = new MessageSerializerImpl();
        final int[] ports = IntStream.rangeClosed(10000, 10005).toArray();
        final TcpClient tcpClient = new TcpClient(serializer, "localhost", ports);
        final AtmConsole console = new AtmConsole(tcpClient);
        console.run();
    }
}
