package org.transformice.modules.lua.system;

// Imports
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.transformice.GameRoom;

public final class LuaRemoveTimer extends VarArgFunction {
    private final GameRoom room;

    /**
     * Creates a new system.removeTimer() function.
     * @param room The given room.
     */
    public LuaRemoveTimer(GameRoom room) {
        this.room = room;
    }

    /**
     * Invokes the system.removeTimer() function.
     * @param args The arguments.
     * @return NIL.
     */
    @Override
    public Varargs invoke(Varargs args) {
        if (args.isnil(1)) {
            this.room.getParseLua().sendLuaMessage("system.removeTimer : argument 1 can't be NIL.");
        } else {
            int timerId = args.toint(1);
            this.room.getParseLua().sendRemoveTimer(timerId);
        }

        return LuaValue.NIL;
    }
}