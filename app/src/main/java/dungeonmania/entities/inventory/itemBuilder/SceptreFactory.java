package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.Player;
import dungeonmania.entities.collectables.Arrow;
import dungeonmania.entities.collectables.Key;
import dungeonmania.entities.collectables.SunStone;
import dungeonmania.entities.collectables.Treasure;
import dungeonmania.entities.collectables.Wood;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public class SceptreFactory implements BuildItem {
    private final String itemType = "sceptre";

    @Override
    public boolean canBuild(Inventory inventory, boolean forceShield) {
        boolean hasWoodOrArrows = inventory.count(Wood.class) >= 1 || inventory.count(Arrow.class) >= 2;
        boolean hasKeyOrTreasure = inventory.hasKey() || inventory.count(Treasure.class) >= 1
                || inventory.count(SunStone.class) >= 2;
        boolean hasSunStone = inventory.count(SunStone.class) >= 1;
        return hasWoodOrArrows && hasKeyOrTreasure && hasSunStone;
    }

    @Override
    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial, Player player) {
        if (removeMaterial) {
            if (inventory.count(Wood.class) >= 1) {
                inventory.removeFirstN(Wood.class, 1);
            } else {
                inventory.removeFirstN(Arrow.class, 2);
            }

            if (inventory.hasTreasure()) {
                inventory.removeNonSunStoneTreasure();
            } else if (inventory.hasKey()) {
                inventory.removeFirstN(Key.class, 1);
            }

            inventory.removeFirstN(SunStone.class, 1);
        }

        return factory.buildSceptre();
    }

    @Override
    public String getItemType() {
        return itemType;
    }

}
