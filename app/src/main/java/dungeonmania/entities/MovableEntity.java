package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class MovableEntity extends Entity {
    public MovableEntity(Position position) {
        super(position);
    }

    //Interactive Entities can use these functions
    public abstract void onOverlap(GameMap map, Entity entity);

    // public abstract void onMovedAway(GameMap map, Entity entity);

    // public abstract void onDestroy(GameMap gameMap);

}
