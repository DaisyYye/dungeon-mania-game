package dungeonmania.entities.collectables.bombState;

import dungeonmania.entities.Entity;
import dungeonmania.entities.collectables.Bomb;
import dungeonmania.map.GameMap;

public class BombInventoryState extends BombState {
    public BombInventoryState(Bomb bomb) {
        super(bomb);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity, Bomb bomb) {
    }

}
