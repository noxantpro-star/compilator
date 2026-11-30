package com.noxantgames.catastrophes;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

public abstract class Disaster {
    public record Ctx(ServerLevel level, BlockPos pos, int lvl, Vec3 dir) {}

    protected final ServerLevel level;
    protected final BlockPos pos;
    protected final int lvl;
    protected final Vec3 dir;
    protected final double cx, cz;
    protected int age = 0;

    protected Disaster(Ctx c) {
        this.level = c.level();
        this.pos = c.pos();
        this.lvl = Math.max(1, Math.min(5, c.lvl()));
        this.dir = c.dir();
        this.cx = pos.getX() + 0.5;
        this.cz = pos.getZ() + 0.5;
    }

    public abstract void tick();
    public abstract boolean finished();
    public void stop() {}

    protected void announce(String msg) {
        for (ServerPlayer p : level.players()) p.sendSystemMessage(Component.literal(msg));
    }
}
