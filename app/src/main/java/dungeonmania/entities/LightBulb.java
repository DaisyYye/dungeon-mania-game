package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class LightBulb extends Entity implements LogicEntity, Observer {
    private boolean activated;
    private LogicCondition logicCondition;

    private List<Conductor> subs = new ArrayList<>();

    public LightBulb(Position position, LogicCondition logic) {
        super(position.asLayer(Entity.ITEM_LAYER));
        setLogicCondition(logic);
        activated = false; // light bulbs always created off
    }

    public void setLogicCondition(LogicCondition logic) {
        this.logicCondition = logic;
    }

    public boolean isActivated() {
        System.err.println("dfs");
        return activated;
    }

    public void subscribe(Conductor s) {
        this.subs.add(s);
    }

    public List<Conductor> getSubscribers() {
        return subs;
    }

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
    public void update(GameMap map) {
        this.activated = logicCondition.updatedBooleanCondition(this, map);
    }
}
