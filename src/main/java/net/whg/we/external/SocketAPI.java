package net.whg.we.external;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import net.whg.we.net.ISocket;

/**
 * An implementation of the ISocket API.
 */
public class SocketAPI implements ISocket {

    private static final String SOCKET_NOT_OPEN_WARNING = "Socket not open!";

    private Socket socket;

    /**
     * Creates a new socket API.
     */
    public SocketAPI() {
        this(null);
    }

    /**
     * Creates a new socket API which wraps an existing Java socket.
     */
    public SocketAPI(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void connect(String ip, int port) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getInputStream() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputStream getOutputStream() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
