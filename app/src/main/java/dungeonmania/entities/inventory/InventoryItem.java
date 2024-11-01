package dungeonmania.entities.inventory;

// import dungeonmania.battles.BattleStatistics;
import dungeonmania.entities.Entity;
import dungeonmania.entities.OverlappableEntity;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

/**
 * An item in the inventory
 */
public abstract class InventoryItem extends OverlappableEntity {
    public InventoryItem(Position position) {
        super(position);
    }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        return true;
    }

    @Override
    public abstract void onOverlap(GameMap map, Entity entity);

    public abstract BattleStatistics applyBuff(BattleStatistics origin);

    // public abstract int getDurability();

}
