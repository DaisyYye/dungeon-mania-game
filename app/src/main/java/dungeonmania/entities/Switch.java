package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Switch extends Conductor implements OverlappableEntity {
    public Switch(Position position) {
        super(position.asLayer(Entity.ITEM_LAYER));
    }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        return true;
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (entity instanceof Boulder) {
            int activationTick = map.getGame().getTick();
            setActivated(true, activationTick);
            setActivationTick(map.getGame().getTick());

            for (Observer observer : getObservers()) {
                observer.update(map);
            }
        }
    }

    public void onMovedAway(GameMap map, Entity entity) {
        if (entity instanceof Boulder) {
            int activationTick = map.getGame().getTick();
            setActivated(false, activationTick);

            for (Observer observer : getObservers()) {
                observer.update(map);
            }
        }
    }
}
