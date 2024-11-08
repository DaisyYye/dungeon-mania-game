package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.entities.enemies.Spider;
import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class SwitchDoor extends Entity implements LogicEntity, OverlappableEntity, Observer {
    private boolean open = false;
    private LogicCondition logicCondition;

    private List<Conductor> subs = new ArrayList<>();

    public SwitchDoor(Position position, LogicCondition logic) {
        super(position.asLayer(Entity.DOOR_LAYER));
        setLogicCondition(logic);
        open = false;
    }

    public void setLogicCondition(LogicCondition logic) {
        this.logicCondition = logic;
    }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        if (open || entity instanceof Spider) {
            return true;
        }
        return (entity instanceof Player && open);
    }

    @Override
    public void onOverlap(GameMap map, Entity entity) {
        if (!(entity instanceof Player)) {
            return;
        }
    }

    public void subscribe(Conductor s) {
        this.subs.add(s);
    }

    public List<Conductor> getSubscribers() {
        return subs;
    }

    @Override
    public void subscribeToAdj(GameMap map, Position p) {
        List<Position> adjPosList = getPosition().getCardinallyAdjacentPositions();
        adjPosList.stream().forEach(node -> {
            List<Entity> entities = map.getEntities(node).stream().filter(e -> (e instanceof Conductor))
                    .collect(Collectors.toList());
            entities.stream().map(Conductor.class::cast).forEach(s -> s.subscribe(this));
            entities.stream().map(Conductor.class::cast).forEach(s -> s.notifyObservers(map));
            entities.stream().map(Conductor.class::cast).forEach(s -> this.subscribe(s));
        });
    }

    @Override
    public boolean isActivated() {
        return open;
    }

    public void setActivated(boolean activated) {
        this.open = activated;
    }

    @Override
    public void update(GameMap map) {
        this.open = logicCondition.updatedBooleanCondition(this, map);
    }
}
