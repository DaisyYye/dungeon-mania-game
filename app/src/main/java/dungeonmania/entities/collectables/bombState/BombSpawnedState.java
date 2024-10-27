package dungeonmania.entities.collectables.bombState;

import dungeonmania.entities.Entity;
import dungeonmania.entities.Player;
import dungeonmania.entities.collectables.Bomb;
import dungeonmania.map.GameMap;

public class BombSpawnedState extends BombState implements OverlapHandler {
    public BombSpawnedState(Bomb bomb) {
        super(bomb);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (entity instanceof Player && ((Player) entity).pickUp(getBomb())) {
            getBomb().getSubscribers().forEach(s -> s.unsubscribe(getBomb()));
            map.destroyEntity(getBomb());
            getBomb().setState(new BombInventoryState(getBomb()));
        }
    }
}
