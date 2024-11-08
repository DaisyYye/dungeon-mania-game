package dungeonmania.entities.collectables;

import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.entities.Conductor;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicEntity;
import dungeonmania.entities.collectables.bombState.BombPlacedState;
import dungeonmania.entities.collectables.bombState.BombSpawnedState;
import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class BombLogical extends Bomb implements LogicEntity {
    private boolean activated;
    private LogicCondition logicCondition;

    public BombLogical(Position position, int radius, LogicCondition logic) {
        super(position, radius);
        setState(new BombSpawnedState(this));
        setLogicCondition(logic);
    }

    public void setLogicCondition(LogicCondition logic) {
        this.logicCondition = logic;
    }

    @Override
    public void onPutDown(GameMap map, Position p) {
        setPosition(Position.translateBy(this.getPosition(), (Position.calculatePositionBetween(getPosition(), p))));
        map.addEntity(this);
        setState(new BombPlacedState(this));
        subscribeToAdj(map, p);
        update(map);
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
        return activated;
    }

    @Override
    public void update(GameMap map) {
        this.activated = logicCondition.updatedBooleanCondition(this, map);
        if (isActivated()) {
            this.activate(map);
        }
    }
}
