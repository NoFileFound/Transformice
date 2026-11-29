package org.transformice.packets.send.login;

// Imports
import java.util.List;
import org.psframework.network.PSSendPacket;
import org.psframework.network.PSSendPacketException;
import org.psframework.utils.PSByteArray;
import org.transformice.GameRoom;
import org.transformice.network.NetByteArray;
import org.transformice.packets.PacketOpcodes;

public final class PacketSendRoomList extends PSSendPacket {
    private final List<GameRoom> roomList;
    private final int gameModeId;
    private final GameRoom defaultRoom;
    private final String defaultRoomName;
    private final byte[] gameModeList = new byte[]{1, 3, 8, 9, 2, 10, 16, 11};

    /**
     * Creates a new packet of SEND_ROOM_LIST.
     * @param roomList The room's list.
     * @param defaultRoomName The default's room name.
     * @param defaultRoom The default's room.
     */
    public PacketSendRoomList(int gameModeId, List<GameRoom> roomList, String defaultRoomName, GameRoom defaultRoom) {
        super(PacketOpcodes.SEND_ROOM_LIST);
        this.roomList = roomList;
        this.gameModeId = gameModeId;
        this.defaultRoomName = defaultRoomName;
        this.defaultRoom = defaultRoom;
    }


    @Override
    public PSByteArray build() throws PSSendPacketException {
        NetByteArray packet = new NetByteArray();
        packet.writeByte(this.gameModeList.length);
        for (byte roomType : this.gameModeList)
            packet.writeByte(roomType);

        packet.writeByte(this.gameModeId);
        for (GameRoom room : this.roomList) {
            if (room.getRoomName().equals("INT-" + this.defaultRoomName))
                continue;

            packet.writeByte(0);
            packet.writeUTF(room.getRoomCommunity(), true);
            packet.writeUTF(room.getRoomCommunity(), true);
            packet.writeUTF(room.getRoomNameSuffix(), true);
            packet.writeUnsignedShort(room.getPlayers().size());
            packet.writeUnsignedByte(room.getMaximumPlayers());
            packet.writeBoolean(room.isFunCorpHighlighedRoom);
            packet.writeBoolean(room.hasAnyRoomModifications());
            if (room.hasAnyRoomModifications()) {
                packet.writeBoolean(room.disableAllShamanSkills);
                packet.writeBoolean(room.disablePhysicalConsumables);
                packet.writeBoolean(room.getIsDisableAdventureMaps());
                packet.writeBoolean(room.getIsEnableMiceCollisions());
                packet.writeBoolean(room.getIsEnableFalLDamage());
                packet.writeUnsignedByte(room.getRoundDuration());
                packet.writeInt(room.getMiceWeight());
                packet.writeShort((short) room.getMaximumPlayers());
                packet.writeByte(room.getMapRotation().size());
                for(int i : room.getMapRotation())
                    packet.writeUnsignedByte(i);
            }
        }

        if (this.gameModeId != 18) {
            packet.writeByte(0);
            if (this.defaultRoom == null) {
                packet.writeUTF("INT", true);
                packet.writeUTF("INT", true);
                packet.writeUTF(this.defaultRoomName, true);
                packet.writeUnsignedShort(0);
                packet.writeUnsignedByte(0);
                packet.writeBoolean(false);
                packet.writeBoolean(false);
            } else {
                packet.writeUTF(this.defaultRoom.getRoomCommunity(), true);
                packet.writeUTF(this.defaultRoom.getRoomCommunity(), true);
                packet.writeUTF(this.defaultRoom.getRoomNameSuffix(), true);
                packet.writeUnsignedShort(this.defaultRoom.getPlayers().size());
                packet.writeUnsignedByte(this.defaultRoom.getMaximumPlayers());
                packet.writeBoolean(this.defaultRoom.isFunCorpHighlighedRoom);
                packet.writeBoolean(this.defaultRoom.hasAnyRoomModifications());
                if (this.defaultRoom.hasAnyRoomModifications()) {
                    packet.writeBoolean(this.defaultRoom.disableAllShamanSkills);
                    packet.writeBoolean(this.defaultRoom.disablePhysicalConsumables);
                    packet.writeBoolean(this.defaultRoom.getIsDisableAdventureMaps());
                    packet.writeBoolean(this.defaultRoom.getIsEnableMiceCollisions());
                    packet.writeBoolean(this.defaultRoom.getIsEnableFalLDamage());
                    packet.writeUnsignedByte(this.defaultRoom.getRoundDuration());
                    packet.writeInt(this.defaultRoom.getMiceWeight());
                    packet.writeShort((short) this.defaultRoom.getMaximumPlayers());
                    packet.writeByte(this.defaultRoom.getMapRotation().size());
                    for (int mapId : this.defaultRoom.getMapRotation()) {
                        packet.writeUnsignedByte(mapId);
                    }
                }
            }
        }

        return packet;
    }
}