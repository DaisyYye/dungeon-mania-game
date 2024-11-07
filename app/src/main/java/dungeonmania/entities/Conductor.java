package dungeonmania.entities;

import dungeonmania.entities.collectables.Bomb;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class Conductor extends Entity {
    private boolean activated;
    private int activationTick;

    public Conductor(Position position) {
        super(position);
    }

    // for coand
    public int getActivationTick() {
        return activationTick;
    }

    // conductors go active
    public boolean isActivated() {
        return activated;
    }

    public void setActivated(boolean activated) {
        this.activated = activated;
    }

    public void setActivationTick(int activationTick) {
        this.activationTick = activationTick;
    }
}
