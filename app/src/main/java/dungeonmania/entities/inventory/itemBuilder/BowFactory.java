package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.Player;
import dungeonmania.entities.collectables.Arrow;
import dungeonmania.entities.collectables.Wood;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public class BowFactory implements BuildItem {
    private final String itemType = "bow";

    @Override
    public boolean canBuild(Inventory inventory, boolean forceShield) {
        return (!forceShield) && (inventory.count(Wood.class) >= 1) && (inventory.count(Arrow.class) >= 3);
    }

    @Override
    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial, Player player) {

        if (removeMaterial) {
            inventory.removeFirstN(Wood.class, 1);
            inventory.removeFirstN(Arrow.class, 3);
        }
        return factory.buildBow();
    }

    @Override
    public String getItemType() {
        return itemType;
    }

}
