package org.transformice.packets.send.room;

// Imports
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;
import org.transformice.packets.PacketOpcodes;

public final class PacketSendRemoveShaman extends PSSendPacket {
    private final int sessionId;

    /**
     * Creates a new packet of SEND_REMOVE_SHAMAN.
     * @param sessionId The player's session id.
     */
    public PacketSendRemoveShaman(int sessionId) {
        super(PacketOpcodes.SEND_REMOVE_SHAMAN);
        this.sessionId = sessionId;
    }


    @Override
    public PSByteArray build() throws PSSendPacketException {
        return new PSByteArray().writeInt(this.sessionId);
    }
}