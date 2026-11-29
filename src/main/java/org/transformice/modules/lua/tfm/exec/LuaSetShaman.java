package org.transformice.modules.lua.tfm.exec;

// Imports
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.transformice.GameRoom;

// Packets
import org.transformice.packets.send.room.PacketSendRemoveShaman;
import org.transformice.packets.send.room.PacketSendShamanInfo;

public final class LuaSetShaman extends VarArgFunction {
    private final GameRoom room;

    /**
     * Creates a new tfm.exec.setShaman() function.
     * @param room The given room.
     */
    public LuaSetShaman(GameRoom room) {
        this.room = room;
    }

    /**
     * Invokes the tfm.exec.setShaman() function.
     * @param args The arguments.
     * @return NIL.
     */
    @Override
    public Varargs invoke(Varargs args) {
        if (args.isnil(1)) {
            this.room.getParseLua().sendLuaMessage("tfm.exec.setGameTime : argument 1 can't be NIL.");
        } else {
            String playerName = args.tojstring(1);
            boolean makeAsShaman = args.isnil(2) || args.toboolean(2);
            if (this.room.getPlayers().get(playerName) != null) {
                this.room.getPlayers().get(playerName).isShaman = makeAsShaman;
                if (makeAsShaman) {
                    this.room.broadcastPacket(new PacketSendShamanInfo(this.room.getPlayers().get(playerName).getSessionId(), 0, this.room.getPlayers().get(playerName).getPlayerData().getShamanType().ordinal(), 0, this.room.getPlayers().get(playerName).getPlayerData().shamanLevel, 0, this.room.getPlayers().get(playerName).getParseSkills().getShamanBadge(), 0, this.room.getPlayers().get(playerName).getPlayerData().shamanSkillsEnabled, true));
                } else {
                    this.room.broadcastPacket(new PacketSendRemoveShaman(this.room.getPlayers().get(playerName).getSessionId()));
                }
            }
        }

        return NIL;
    }
}