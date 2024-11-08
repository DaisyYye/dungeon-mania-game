package dungeonmania.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dungeonmania.map.GameMap;
import dungeonmania.util.Position;

public class Wire extends Conductor implements Observer {
    private List<Conductor> subs = new ArrayList<>();
    private Wire nextWire;

    public Wire(Position position) {
        super(position.asLayer(Entity.ITEM_LAYER));
        setActivated(false);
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

    public void findNextWire(GameMap map) {
        List<Conductor> adj = findNeighbours(map);
        for (Conductor c : adj) {
            if (c instanceof Wire && c != this) {
                this.nextWire = ((Wire) c);
                break;
            }
        }
    }

    public void setNextWire(Wire next) {
        this.nextWire = next;
    }

    @Override
    public boolean canMoveOnto(GameMap map, Entity entity) {
        return true;
    }

    @Override
    public void update(GameMap map) {
        List<Conductor> adjConductors = findNeighbours(map);

        boolean wasActivated = isActivated();
        for (Conductor c : adjConductors) {
            if (c.isActivated()) {
                setActivated(true);
                break;
            }
        }

        if (isActivated() && !wasActivated && nextWire != null) {
            nextWire.setActivated(true);
            nextWire.update(map);
        }

        // for (Conductor c : adjConductors) {
        //     if (c.isActivated()) {
        //         setActivated(true);
        //     }
        // }

        // if (this.isActivated()) {
        //     if (nextWire != null) {
        //         nextWire.setActivated(true);
        //     }
        // }

        for (Observer o : getObservers()) {
            o.update(map);
        }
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

    // @Override
    // public void subscribe(Observer observer) {
    //     observers.add(observer);
    // }

    // @Override
    // public void unsubscribe(Observer observer) {
    //     observers.remove(observer);
    // }

    // @Override
    // public void notifyObservers(GameMap map) {
    //     for (Observer observer : observers) {
    //         if (isActivated()) {
    //             observer.update(map);
    //         }
    //     }
    // }
}
