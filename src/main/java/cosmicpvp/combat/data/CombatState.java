package cosmicpvp.combat.data;

public class CombatState {

    private static final long COMBAT_TIMEOUT = 15L * 20L;

    private boolean inCombat;
    private long lastCombatTick;

    public CombatState() {
        this.inCombat = false;
        this.lastCombatTick = 0;
    }

    public void registerCombat(long currentTick) {
        this.inCombat = true;
        this.lastCombatTick = currentTick;
    }

    public boolean tick(long currentTick) {
        if (inCombat && currentTick - lastCombatTick >= COMBAT_TIMEOUT) {
            inCombat = false;
            return true;
        }

        return false;
    }

    public boolean isInCombat() {
        return inCombat;
    }

    public long getLastCombatTick() {
        return lastCombatTick;
    }
}
