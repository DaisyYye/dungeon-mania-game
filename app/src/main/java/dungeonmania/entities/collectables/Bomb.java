package dungeonmania.entities.collectables;

import dungeonmania.util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.battles.BattleStatistics;
import dungeonmania.entities.Entity;
import dungeonmania.entities.Player;
import dungeonmania.entities.Switch;
import dungeonmania.entities.collectables.bombState.BombInventoryState;
import dungeonmania.entities.collectables.bombState.BombPlacedState;
import dungeonmania.entities.collectables.bombState.BombSpawnedState;
import dungeonmania.entities.collectables.bombState.BombState;
import dungeonmania.entities.inventory.InventoryItem;
import dungeonmania.map.GameMap;

public class Bomb extends InventoryItem implements BattleItems {
    public static final int DEFAULT_RADIUS = 1;
    private int radius;
    private BombState state;

    private List<Switch> subs = new ArrayList<>();

    public Bomb(Position position, int radius) {
        super(position);
        this.state = new BombSpawnedState(this);
        this.radius = radius;
    }

    public void subscribe(Switch s) {
        this.subs.add(s);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (state instanceof BombSpawnedState) {
            if (entity instanceof Player && ((Player) entity).pickUp(this)) {
                getSubscribers().forEach(s -> s.unsubscribe(this));
                map.destroyEntity(this);
                setState(new BombInventoryState(this));
            }
        }
    }

    public int getRadius() {
        return radius;
    }

    public void onPutDown(GameMap map, Position p) {
        setPosition(Position.translateBy(this.getPosition(), (Position.calculatePositionBetween(getPosition(), p))));
        map.addEntity(this);
        setState(new BombPlacedState(this));
        List<Position> adjPosList = getPosition().getCardinallyAdjacentPositions();
        adjPosList.stream().forEach(node -> {
            List<Entity> entities = map.getEntities(node).stream().filter(e -> (e instanceof Switch))
                    .collect(Collectors.toList());
            entities.stream().map(Switch.class::cast).forEach(s -> s.subscribe(this, map));
            entities.stream().map(Switch.class::cast).forEach(s -> this.subscribe(s));
        });
    }

    @Override
    public BattleStatistics applyBuff(BattleStatistics origin) {
        return BattleStatistics.applyBuff(origin, new BattleStatistics(0, 0, 0, 1, 1, false, false));
    }

    @Override
    public int getDurability() {
        return Integer.MAX_VALUE;
    }

    public List<Switch> getSubscribers() {
        return subs;
    }

    public void setState(BombState state) {
        this.state = state;
    }

    public void activate(GameMap map) {
        int x = getPosition().getX();
        int y = getPosition().getY();
        for (int i = x - getRadius(); i <= x + getRadius(); i++) {
            for (int j = y - getRadius(); j <= y + getRadius(); j++) {
                map.destroyEntitiesOnPosition(i, j);
            }
        }
    }

}
