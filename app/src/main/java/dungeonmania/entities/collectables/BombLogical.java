package dungeonmania.entities.collectables;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.Game;
import dungeonmania.entities.Conductor;
import dungeonmania.entities.Entity;
import dungeonmania.entities.LogicEntity;
import dungeonmania.entities.Switch;
import dungeonmania.entities.collectables.bombState.BombPlacedState;
import dungeonmania.entities.collectables.bombState.BombSpawnedState;
import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class BombLogical extends Bomb implements LogicEntity {
    private List<Switch> subs = new ArrayList<>();
    private boolean activated;
    private LogicCondition logicCondition;

    public BombLogical(Position position, int radius, LogicCondition logic) {
        super(position, radius);
        setState(new BombSpawnedState(this));
    }

    @Override //general conductors
    public void subscribe(Switch s) {
        this.subs.add(s);
    }

    @Override
    public List<Switch> getSubscribers() {
        return subs;
    }

    @Override
    public void onPutDown(GameMap map, Position p) {
        setPosition(Position.translateBy(this.getPosition(), (Position.calculatePositionBetween(getPosition(), p))));
        map.addEntity(this);
        setState(new BombPlacedState(this));
        List<Position> adjPosList = getPosition().getCardinallyAdjacentPositions();
        adjPosList.stream().forEach(node -> {
            List<Entity> entities = map.getEntities(node).stream().filter(e -> (e instanceof Conductor))
                    .collect(Collectors.toList());
            entities.stream().map(Conductor.class::cast).forEach(s -> s.subscribe(this, map));
            entities.stream().map(Conductor.class::cast).forEach(s -> this.subscribe(s));
        });
    }

    public void setLogicCondition(LogicCondition logic) {
        this.logicCondition = logic;
    }

    @Override
    public boolean isActivated() {
        return activated;
    }

    @Override
    public void updateActivationCondition(Game game) {
        this.activated = logicCondition.hasActivatedCondition(this, game);
    }

    //Overirde this to use logic conditon rules 

}
