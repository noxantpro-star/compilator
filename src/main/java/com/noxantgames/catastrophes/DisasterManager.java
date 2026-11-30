package com.noxantgames.catastrophes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public final class DisasterManager {
    private static final List<Disaster> ACTIVE = new ArrayList<>();
    private static final List<Carve> CARVES = new ArrayList<>();
    /** Si false : effets visuels + dégâts aux entités, mais aucun bloc détruit. */
    public static boolean destruction = true;

    private DisasterManager() {}

    public static void add(Disaster d) { ACTIVE.add(d); }

    public static void carve(ServerLevel l, int x, int y, int z, int r, double ky) {
        if (destruction) CARVES.add(new Carve(l, x, y, z, r, ky));
    }

    public static Level.ExplosionInteraction mode() {
        return destruction ? Level.ExplosionInteraction.TNT : Level.ExplosionInteraction.NONE;
    }

    public static void tick() {
        for (Disaster d : new ArrayList<>(ACTIVE)) {
            try {
                d.tick();
                d.age++;
                if (d.finished()) { d.stop(); ACTIVE.remove(d); }
            } catch (Exception e) {
                e.printStackTrace();
                ACTIVE.remove(d);
            }
        }
        for (Iterator<Carve> it = CARVES.iterator(); it.hasNext();) {
            if (it.next().tick()) it.remove();
        }
    }

    public static int stopAll() {
        int n = ACTIVE.size();
        for (Disaster d : ACTIVE) { try { d.stop(); } catch (Exception ignored) {} }
        ACTIVE.clear();
        CARVES.clear();
        return n;
    }
}
