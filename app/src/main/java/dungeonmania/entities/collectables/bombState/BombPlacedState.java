package dungeonmania.entities.collectables.bombState;

import dungeonmania.entities.Entity;
import dungeonmania.entities.collectables.Bomb;
import dungeonmania.map.GameMap;

public class BombPlacedState extends BombState {
    public BombPlacedState(Bomb bomb) {
        super(bomb);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity, Bomb bomb) {
    }

}
