package org.transformice.packets.send.shop;

// Imports
import java.util.Arrays;
import java.util.Map;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;
import org.transformice.network.NetByteArray;
import org.transformice.packets.PacketOpcodes;

public final class PacketSendShopShamanItems extends PSSendPacket {
    private final Map<Integer, String> shamanItems;
    private final String shamanLook;

    /**
     * Sends a new packet of SEND_SHOP_SHAMAN_ITEMS.
     * @param shamanItems The player's shaman item list.
     * @param shamanLook The player's shaman look.
     */
    public PacketSendShopShamanItems(Map<Integer, String> shamanItems, String shamanLook) {
        super(PacketOpcodes.SEND_SHOP_SHAMAN_ITEMS);
        this.shamanItems = shamanItems;
        this.shamanLook = shamanLook;
    }


    @Override
    public PSByteArray build() throws PSSendPacketException {
        NetByteArray packet = new NetByteArray();
        packet.writeShort((short)shamanItems.size());
        for(var entry : shamanItems.entrySet()) {
            packet.writeShort(entry.getKey().shortValue());
            packet.writeBoolean(Arrays.stream(shamanLook.split(",")).anyMatch(e -> e.trim().equals(String.valueOf(entry.getKey()))));
            if(entry.getValue().contains("_")) {
                String[] itemSplitted = entry.getValue().split("_");
                String custom = (itemSplitted.length >= 2) ? itemSplitted[1] : "";
                String[] realCustom = custom.isEmpty() ? new String[0] : custom.split("\\+");
                packet.writeByte(realCustom.length + 1);
                for (String customPart : realCustom) {
                    packet.writeInt(Integer.parseInt(customPart, 16));
                }
            } else {
                packet.writeByte(0);
            }
        }

        return packet;
    }
}