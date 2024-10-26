package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class MovableEntity extends Entity {
    public MovableEntity(Position position) {
        super(position);
    }

    public abstract void onOverlap(GameMap map, Entity entity);
}
