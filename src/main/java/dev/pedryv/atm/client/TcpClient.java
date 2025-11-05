package dev.pedryv.atm.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class TcpClient {
    private final Logger logger = Logger.getLogger(TcpClient.class.getSimpleName());
    private final String host;
    private final int[] ports;
    private Socket socket;

    public TcpClient(String host, int[] ports) {
        this.host = host;
        this.ports = ports;
    }

    public void connect() throws IOException {
        if (socket == null) {
            Iterator<Integer> it = Arrays.stream(ports).iterator();
            while (it.hasNext() && socket == null) {
                try {
                    socket = new Socket(this.host, it.next());
                    logger.info("Connection established to " + socket.getInetAddress());
                } catch (Exception e) {
                    logger.log(Level.SEVERE, e.getMessage());
                }
            }
        }
    }

    public void disconnect() throws IOException {
        socket.close();
        socket = null;
    }

    public InputStream getInputStream() throws IOException {
        return socket.getInputStream();
    }

    public OutputStream getOutStream() throws IOException {
        return socket.getOutputStream();
    }
}
