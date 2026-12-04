
package cosmicpvp.enchantments.data;

import java.util.UUID;

public class RageState {

    private static final long COMBO_TIMEOUT = 15L * 20L;

    private int combo;
    private UUID currentTarget;
    private long lastActivityTick;

    public RageState() {
        reset();
    }

    public void registerHit(UUID target, long currentTick) {
        if (currentTarget == null || !currentTarget.equals(target)) {
            combo = 1;
        } else {
            combo++;
        }

        currentTarget = target;
        lastActivityTick = currentTick;
    }

    public void onReceiveHit() {
        reset();
    }

    public void tick(long currentTick) {
        if (combo > 0 && currentTick - lastActivityTick >= COMBO_TIMEOUT) {
            reset();
        }
    }

    public void reset() {
        combo = 0;
        currentTarget = null;
        lastActivityTick = 0;
    }

    public int getCombo() {
        return combo;
    }

    public UUID getCurrentTarget() {
        return currentTarget;
    }
}
