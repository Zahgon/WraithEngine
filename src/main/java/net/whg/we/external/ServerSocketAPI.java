package net.whg.we.external;

import java.io.IOException;
import java.net.ServerSocket;
import net.whg.we.net.IServerSocket;
import net.whg.we.net.ISocket;

public class ServerSocketAPI implements IServerSocket {

    private ServerSocket socket;

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start(int port) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISocket waitForClient() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLocalPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
