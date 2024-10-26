package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class InteractiveEntity extends Entity {
    public InteractiveEntity(Position position) {
        super(position);
    }

    //Interactive Entities can use these functions
    public abstract void onMovedAway(GameMap map, Entity entity);

    public abstract void onDestroy(GameMap gameMap);

}
