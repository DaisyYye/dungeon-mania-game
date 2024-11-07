package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.Player;
import dungeonmania.entities.buildables.MidnightArmour;
import dungeonmania.entities.collectables.SunStone;
import dungeonmania.entities.collectables.Sword;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public class MidnightArmourFactory implements BuildItem {
    private final String itemType = "midnight_armour";

    @Override
    public boolean canBuild(Inventory inventory, boolean forceShield) {
        boolean hasSword = inventory.count(Sword.class) >= 1;
        boolean hasSunStone = inventory.count(SunStone.class) >= 1;

        return hasSword && hasSunStone;
    }

    @Override
    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial, Player player) {
        if (removeMaterial) {
            inventory.removeFirstN(Sword.class, 1);
            inventory.removeFirstN(SunStone.class, 1);
        }
        MidnightArmour midnightArmour = (MidnightArmour) factory.buildMidnightArmour();

        player.wear(midnightArmour);

        return midnightArmour;
    }

    @Override
    public String getItemType() {
        return itemType;
    }
}
