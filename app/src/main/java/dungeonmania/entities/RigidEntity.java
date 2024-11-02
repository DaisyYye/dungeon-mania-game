package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class RigidEntity extends Entity {
    public RigidEntity(Position position) {
        super(position);
    }

    public abstract void onOverlap(GameMap map, Entity entity);
}
