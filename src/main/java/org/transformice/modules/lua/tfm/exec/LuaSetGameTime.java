package org.transformice.modules.lua.tfm.exec;

// Imports
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.transformice.GameRoom;

public final class LuaSetGameTime extends VarArgFunction {
    private final GameRoom room;

    /**
     * Creates a new tfm.exec.setGameTime() function.
     * @param room The given room.
     */
    public LuaSetGameTime(GameRoom room) {
        this.room = room;
    }

    /**
     * Invokes the tfm.exec.setGameTime() function.
     * @param args The arguments.
     * @return NIL.
     */
    @Override
    public Varargs invoke(Varargs args) {
        if (args.isnil(1)) {
            this.room.getParseLua().sendLuaMessage("tfm.exec.setGameTime : argument 1 can't be NIL.");
        } else {
            int time = args.toint(1);
            boolean init = args.isnil(2) || args.toboolean(2);
            this.room.setRoundTime(time, init);
        }

        return NIL;
    }
}