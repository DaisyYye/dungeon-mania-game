package dungeonmania.entities.inventory.itemBuilder;

import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.inventory.Inventory;
import dungeonmania.entities.inventory.InventoryItem;

public interface ItemBuilder {
    public boolean canBuild(Inventory inventory, boolean forceShield);

    public InventoryItem build(EntityFactory factory, Inventory inventory, boolean removeMaterial);

    public String getItemType();
}
