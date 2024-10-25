package dungeonmania.entities.collectables.bombState;

import dungeonmania.map.GameMap;
import dungeonmania.entities.Entity;
import dungeonmania.entities.collectables.Bomb;

public abstract class BombState {
    private Bomb bomb;

    public BombState(Bomb bomb) {
        this.bomb = bomb;
    }

    public void onOverlap(GameMap map, Entity entity) {
    }

    protected Bomb getBomb() {
        return bomb;
    }
}
