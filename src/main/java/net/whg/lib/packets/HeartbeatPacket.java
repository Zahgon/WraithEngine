package net.whg.lib.packets;

import java.io.DataOutput;
import net.whg.we.net.IPacketSender;
import net.whg.we.net.packets.IBinaryPacket;

/**
 * Sent periodically over the network to indicate the connection is still
 * active.
 */
public class HeartbeatPacket implements IBinaryPacket {

    public static final long PACKET_ID = 8716237733363712L;

    private final IPacketSender sender;

    /**
     * Creates a new heartbeat packet to be sent.
     */
    public HeartbeatPacket() {
        this(null);
    }

    /**
     * Creates a new received heartbeat packet from the given sender.
     *
     * @param sender
     *     - The packet sender.
     */
    HeartbeatPacket(IPacketSender sender) {
        this.sender = sender;
    }

    @Override
    public void handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getPacketID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(DataOutput out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IPacketSender getSender() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
