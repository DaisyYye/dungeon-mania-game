package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public class MidnightArmourFactory implements BuildItem {
    private final String itemType = "midnight_armour";

    @Override
    public boolean canBuild(Inventory inventory, boolean forceShield) {
        // boolean hasSword = inventory.count(Sword.class) >= 1;
        // boolean hasSunStone = inventory.count(SunStone.class) >= 1;
        // boolean noZombies = inventory.getGameMap().hasNoZombies();

        // return hasSword && hasSunStone && noZombies;
        return false;
    }

    @Override
    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial) {
        // if (removeMaterial) {
        //     inventory.removeFirstN(Sword.class, 1);
        //     inventory.removeFirstN(SunStone.class, 1);
        // }

        return factory.buildMidnightArmour();
    }

    @Override
    public String getItemType() {
        return itemType;
    }
}
