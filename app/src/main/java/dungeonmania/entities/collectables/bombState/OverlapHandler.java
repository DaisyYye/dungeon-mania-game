package dungeonmania.entities.collectables.bombState;

import dungeonmania.entities.Entity;
import dungeonmania.map.GameMap;

public interface OverlapHandler {
    void onOverlap(GameMap map, Entity entity);
}
