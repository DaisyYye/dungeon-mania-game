package dungeonmania.entities.collectables.bombState;

import dungeonmania.map.GameMap;
import dungeonmania.entities.Entity;
import dungeonmania.entities.collectables.Bomb;

public abstract class BombState {
    private Bomb bomb;

    public BombState(Bomb bomb) {
        this.bomb = bomb;
    }

    public abstract void onOverlap(GameMap map, Entity entity, Bomb bomb);

}
