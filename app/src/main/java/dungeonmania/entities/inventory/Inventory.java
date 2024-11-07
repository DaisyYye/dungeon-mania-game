package dungeonmania.entities.inventory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.entities.Entity;
import dungeonmania.entities.EntityFactory;
import dungeonmania.entities.Player;
import dungeonmania.entities.buildables.Bow;
import dungeonmania.entities.buildables.Sceptre;
import dungeonmania.entities.collectables.Key;
import dungeonmania.entities.collectables.SunStone;
import dungeonmania.entities.collectables.Sword;
import dungeonmania.entities.collectables.Treasure;
import dungeonmania.entities.collectables.Useable;
import dungeonmania.entities.inventory.itemBuilder.BowFactory;
import dungeonmania.entities.inventory.itemBuilder.BuildItem;
import dungeonmania.entities.inventory.itemBuilder.MidnightArmourFactory;
import dungeonmania.entities.inventory.itemBuilder.SceptreFactory;
import dungeonmania.entities.inventory.itemBuilder.ShieldFactory;

public class Inventory {
    private List<InventoryItem> items = new ArrayList<>();
    private List<BuildItem> factories = new ArrayList<>();

    public Inventory() {
        factories.add(new BowFactory());
        factories.add(new ShieldFactory());
        factories.add(new MidnightArmourFactory());
        factories.add(new SceptreFactory());
    }

    public boolean add(InventoryItem item) {
        if (item instanceof Key && hasKey()) {
            return false;
        }
        items.add(item);
        return true;
    }

    public void remove(InventoryItem item) {
        items.remove(item);
    }

    public List<String> getBuildables() {
        List<String> buildables = new ArrayList<>();
        for (BuildItem itemFactory : factories) {
            if (itemFactory.canBuild(this, false)) {
                buildables.add(itemFactory.getItemType());
            }
        }
        return buildables;
    }

    public InventoryItem checkBuildCriteria(String entity, Player p, boolean remove, boolean forceShield,
            EntityFactory factory) {
        for (BuildItem itemFactory : factories) {
            if (!itemFactory.getItemType().equals(entity)) {
                continue;
            }
            if (itemFactory.canBuild(this, forceShield)) {
                return itemFactory.build(factory, this, remove, p);
            }
        }
        return null;
    }

    public <T extends InventoryItem> T getFirst(Class<T> itemType) {
        for (InventoryItem item : items)
            if (itemType.isInstance(item))
                return itemType.cast(item);
        return null;
    }

    public <T extends InventoryItem> int count(Class<T> itemType) {
        int count = 0;
        for (InventoryItem item : items)
            if (itemType.isInstance(item))
                count++;
        return count;
    }

    public Entity getEntity(String itemUsedId) {
        for (InventoryItem item : items)
            if (((Entity) item).getId().equals(itemUsedId))
                return (Entity) item;
        return null;
    }

    public List<Entity> getEntities() {
        return items.stream().map(Entity.class::cast).collect(Collectors.toList());
    }

    public <T> List<T> getEntities(Class<T> clz) {
        return items.stream().filter(clz::isInstance).map(clz::cast).collect(Collectors.toList());
    }

    public boolean hasWeapon() {
        return getFirst(Sword.class) != null || getFirst(Bow.class) != null;
    }

    public Useable getWeapon() {
        Useable weapon = getFirst(Sword.class);
        if (weapon == null)
            return getFirst(Bow.class);
        return weapon;
    }

    public boolean hasSceptre() {
        return getFirst(Sceptre.class) != null;
    }

    public Sceptre getSceptre() {
        return getFirst(Sceptre.class);
    }

    public <T extends InventoryItem> boolean removeFirstN(Class<T> itemType, int count) {
        int removedCount = 0;
        Iterator<InventoryItem> iterator = items.iterator();

        while (iterator.hasNext() && removedCount < count) {
            InventoryItem item = iterator.next();
            if (itemType.isInstance(item)) {
                iterator.remove();
                removedCount++;
            }
        }

        return removedCount > 0;
    }

    public boolean removeNonSunStoneTreasure() {
        Iterator<InventoryItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            InventoryItem item = iterator.next();
            if (item instanceof Treasure && !(item instanceof SunStone)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public int countUsableTreasures() {
        return (int) items.stream().filter(item -> item instanceof Treasure && !(item instanceof SunStone)).count();
    }

    public boolean hasKey() {
        return items.stream().anyMatch(item -> item instanceof Key);
    }

    public boolean removeKey() {
        return items.removeIf(item -> item instanceof Key);
    }

    public boolean hasTreasure() {
        return items.stream().anyMatch(item -> item instanceof Treasure && !(item instanceof SunStone));
    }

    public List<InventoryItem> getitems() {
        return items;
    }
}
