package dungeonmania.entities;

import dungeonmania.map.GameMap;

public interface Observer {
    public void update(GameMap map);
}
