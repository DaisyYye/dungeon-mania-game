package dungeonmania.entities.buildables;

import dungeonmania.entities.Entity;
import dungeonmania.entities.collectables.Useable;
import dungeonmania.entities.inventory.InventoryItem;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public abstract class Buildable extends InventoryItem implements Useable {
    public Buildable(Position position) {
        super(position);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        return;
    }

}
