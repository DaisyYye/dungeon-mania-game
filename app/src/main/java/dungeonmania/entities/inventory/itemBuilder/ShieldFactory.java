package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.collectables.Key;
import dungeonmania.entities.collectables.SunStone;
import dungeonmania.entities.collectables.Treasure;
import dungeonmania.entities.collectables.Wood;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public class ShieldFactory implements BuildItem {
    private final String itemType = "shield";

    @Override
    public boolean canBuild(Inventory inventory, boolean forceShield) {
        return inventory.count(Wood.class) >= 2
                && (inventory.count(Treasure.class) >= 1 || inventory.count(Key.class) >= 1);
    }

    @Override
    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial) {
        if (removeMaterial) {
            inventory.removeFirstN(Wood.class, 2);
            if (inventory.count(Treasure.class) >= 1) {
                inventory.removeFirstN(Treasure.class, 1);
            } else if (inventory.count(Key.class) >= 1) {
                inventory.removeFirstN(Key.class, 1);
            } else {
                inventory.removeFirstN(SunStone.class, 1);
            }
        }
        return factory.buildShield();
    }

    @Override
    public String getItemType() {
        return itemType;
    }

}
