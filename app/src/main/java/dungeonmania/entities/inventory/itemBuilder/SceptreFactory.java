package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.collectables.Arrow;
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
        boolean hasKeyOrTreasure = inventory.hasKey() || inventory.count(Treasure.class) >= 1;
        // need to add thet sunstone can be used as key or treasure
        boolean hasSunStone = inventory.count(SunStone.class) >= 1;

        return hasWoodOrArrows && hasKeyOrTreasure && hasSunStone;
    }

    @Override
    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial) {
        // if (removeMaterial) {
        //     if (inventory.count(Wood.class) >= 1) {
        //         inventory.removeFirstN(Wood.class, 1);
        //     } else {
        //         inventory.removeFirstN(Arrow.class, 2);
        //     }

        //     if (inventory.hasKey()) {
        //         inventory.removeKey();
        //     } else if (inventory.count(Treasure.class) >= 1) {
        //         inventory.removeFirstN(Treasure.class, 1);
        //     } else {
        //         inventory.removeFirstN(SunStone.class, 1);
        //     }

        //     inventory.removeFirstN(SunStone.class, 1);
        // }

        return factory.buildSceptre();
    }

    @Override
    public String getItemType() {
        return itemType;
    }

}
