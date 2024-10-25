package dungeonmania.entities.collectables.bombState;

import dungeonmania.entities.Entity;
import dungeonmania.entities.Player;
import dungeonmania.entities.collectables.Bomb;
import dungeonmania.map.GameMap;

public class BombSpawnedState extends BombState {
    public BombSpawnedState(Bomb bomb) {
        super(bomb);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity, Bomb bomb) {
        if (entity instanceof Player && ((Player) entity).pickUp(bomb)) {
            bomb.getSubscribers().forEach(s -> s.unsubscribe(bomb));
            map.destroyEntity(bomb);
            bomb.setState(new BombInventoryState(bomb));
        }
    }
}
