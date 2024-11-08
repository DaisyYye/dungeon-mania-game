package dungeonmania.entities;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public interface LogicEntity {
    boolean isActivated();

    void subscribeToAdj(GameMap map, Position p);

}
