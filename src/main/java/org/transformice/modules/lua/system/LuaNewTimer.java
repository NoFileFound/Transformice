package org.transformice.modules.lua.system;

// Imports
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.VarArgFunction;
import org.transformice.GameRoom;

public final class LuaNewTimer extends VarArgFunction {
    private final GameRoom room;

    /**
     * Creates a new system.newTimer() function.
     * @param room The given room.
     */
    public LuaNewTimer(GameRoom room) {
        this.room = room;
    }

    /**
     * Invokes the system.newTimer() function.
     * @return The last timer id.
     */
    @Override
    public Varargs invoke(Varargs args) {
        if (args.isnil(1)) {
            this.room.getParseLua().sendLuaMessage("system.newTimer : argument 1 can't be NIL.");
        } else if (!args.isfunction(1)) {
            this.room.getParseLua().sendLuaMessage("system.newTimer : Argument 1 must be Function.");
        } else if(args.isnil(2)) {
            this.room.getParseLua().sendLuaMessage("system.newTimer : argument 2 can't be NIL.");
        } else {
            LuaFunction callback = args.checkfunction(1);
            int time = args.toint(2);
            boolean loop = args.toboolean(3);
            Varargs callbackArgs = LuaValue.varargsOf(new LuaValue[] {args.arg(4), args.arg(5), args.arg(6), args.arg(7)});
            int timerId = this.room.getParseLua().sendNewTimer(callback, time, loop, callbackArgs);
            return LuaValue.valueOf(timerId);
        }

        return LuaValue.NIL;
    }
}