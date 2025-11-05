package dev.pedryv.atm.client;

import dev.pedryv.atm.net.MessageSerializer;
import dev.pedryv.atm.net.MessageSerializerImpl;

import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final MessageSerializer serializer = new MessageSerializerImpl();
        final int[] ports = IntStream.rangeClosed(10000, 10005).toArray();
        final TcpClient tcpClient = new TcpClient("127.0.0.1", ports);
        final AtmConsole console = new AtmConsole(serializer, tcpClient);
        console.run();
    }
}
