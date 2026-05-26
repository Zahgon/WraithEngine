package net.whg.we.net.server;

import java.io.IOException;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.whg.we.net.IDataHandler;
import net.whg.we.net.IPacket;
import net.whg.we.net.IServerSocket;

/**
 * A standard implementation for a TCP, multithreaded server.
 */
public class SimpleServer implements IServer {

    private static final Logger logger = LoggerFactory.getLogger(SimpleServer.class);

    private final List<IConnectedClient> connectedClients = Collections.synchronizedList(new ArrayList<>());

    private final BlockingQueue<IPacket> packets = new ArrayBlockingQueue<>(256);

    private IClientHandler clientHandler;

    private IDataHandler dataHandler;

    private IServerSocket socket;

    private volatile boolean activeServerThread;

    @Override
    public void setClientHandler(IClientHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDataHandler(IDataHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start(IServerSocket socket, int port) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void startServerSocket(int port) throws IOException {
        socket.start(port);
        logger.info("Started server socket on port {}.", socket.getLocalPort());
        activeServerThread = true;
        var thread = new Thread(new ListenerThread());
        thread.setName("server-thread");
        thread.setDaemon(false);
        thread.start();
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void tryCloseSocket() {
        try {
            socket.close();
        } catch (IOException e) {
            logger.error("Failed to close server socket!", e);
        }
    }

    /**
     * Kicks all clients currently connected.
     */
    public void kickAllClients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRunning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<IConnectedClient> getConnectedClients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handlePackets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The thread in charge of listening for incoming client connections.
     */
    private class ListenerThread implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void listenForClients() throws IOException {
            while (activeServerThread) {
                var s = socket.waitForClient();
                var client = new ServerClient(s, dataHandler);
                var ip = s.getIP();
                logger.info("Client '{}' connected.", ip);
                var thread = new Thread(new ClientThread(client));
                thread.setName("client-" + ip);
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    /**
     * The thread in charge of receiving incoming data from clients.
     */
    private class ClientThread implements Runnable {

        private final IConnectedClient client;

        public ClientThread(IConnectedClient client) {
            this.client = client;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
