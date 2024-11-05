package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.Player;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public interface BuildItem {
    public boolean canBuild(Inventory inventory, boolean forceShield);

    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial, Player player);

    public String getItemType();
}
