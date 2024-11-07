package dungeonmania.entities;

import dungeonmania.map.GameMap;

public interface OverlappableEntity {
    public abstract void onOverlap(GameMap map, Entity entity);
}
