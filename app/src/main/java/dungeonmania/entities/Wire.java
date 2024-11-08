package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Wire extends Conductor implements Observer {
    private List<Conductor> subs = new ArrayList<>();
    private boolean switchOn;

    public Wire(Position position) {
        super(position.asLayer(Entity.ITEM_LAYER));
        setActivated(false, getActivationTick());
        this.switchOn = false;
    }

    @Override
    public void update(GameMap map) {
        List<Conductor> adjConductors = findNeighbours(map);
        for (Conductor c : adjConductors) {
            if (c.isActivated() && !(this.isActivated()) && c != this) {
                setActivated(true, map.getGame().getTick());
                updateWireLine(map);
            }
        }

        for (Observer o : getObservers()) {
            o.update(map);
        }
    }

    public void updateWireLine(GameMap map) {
        List<Wire> adjConductors = findNeighbours(map).stream().filter(Wire.class::isInstance).map(Wire.class::cast)
                .toList();

        if (!this.isActivated()) {
            for (Wire neighbor : adjConductors) {
                if (neighbor.isActivated()) {
                    setActivated(true, map.getGame().getTick());
                    break;
                }
            }
        }

        if (this.isActivated()) {
            for (Wire neighbor : adjConductors) {
                if (!neighbor.isActivated()) {
                    neighbor.updateWireLine(map);
                }
            }
        }
    }

    public List<Conductor> findNeighbours(GameMap map) {
        List<Conductor> allConductors = map.getEntities(Conductor.class);
        List<Conductor> adjConductors = new ArrayList<>();

        for (Conductor conductor : allConductors) {
            if (Position.isAdjacent(conductor.getPosition(), getPosition())) {
                adjConductors.add(conductor);
            }
        }

        return adjConductors;
    }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        return true;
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

    public void subscribe(Conductor conductor) {
        subs.add(conductor);
    }

    public List<Conductor> getSubscribers() {
        return subs;
    }

}
